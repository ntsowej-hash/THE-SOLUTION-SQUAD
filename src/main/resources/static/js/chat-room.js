// Chat Room JavaScript with WebSocket

let stompClient = null;
let username = null;
let connectedUsers = new Set();

const usernamePage = document.querySelector('#username-page');
const chatPage = document.querySelector('#chat-page');
const usernameForm = document.querySelector('#usernameForm');
const messageForm = document.querySelector('#messageForm');
const messageInput = document.querySelector('#message');
const messageArea = document.querySelector('#messageArea');
const usersList = document.querySelector('#usersList');

// Colors for user avatars
const colors = [
    '#2196F3', '#32c787', '#00BCD4', '#ff5652',
    '#ffc107', '#ff85af', '#FF9800', '#39bbb0'
];

// Connect to WebSocket
function connect(event) {
    event.preventDefault();
    
    username = document.querySelector('#name').value.trim();
    
    if(username) {
        usernamePage.classList.add('hidden');
        chatPage.classList.remove('hidden');
        
        // Update current user name
        document.querySelector('#currentUserName').textContent = username;
        
        // Create WebSocket connection
        const socket = new SockJS('/ws');
        stompClient = Stomp.over(socket);
        
        stompClient.connect({}, onConnected, onError);
    }
}

function onConnected() {
    // Subscribe to the Public Topic
    stompClient.subscribe('/topic/public', onMessageReceived);

    // Tell your username to the server
    stompClient.send("/app/chat.addUser",
        {},
        JSON.stringify({sender: username, type: 'JOIN'})
    );
    
    // Add user to connected users
    connectedUsers.add(username);
    updateUsersList();
}

function onError(error) {
    console.error('Could not connect to WebSocket server. Please refresh this page to try again!', error);
    showErrorMessage('Connection failed. Please refresh the page.');
}

function sendMessage(event) {
    event.preventDefault();
    
    const messageContent = messageInput.value.trim();
    
    if(messageContent && stompClient) {
        const chatMessage = {
            sender: username,
            content: messageInput.value,
            type: 'CHAT'
        };
        
        stompClient.send("/app/chat.sendMessage", {}, JSON.stringify(chatMessage));
        messageInput.value = '';
    }
}

function onMessageReceived(payload) {
    const message = JSON.parse(payload.body);
    
    const messageElement = document.createElement('div');
    
    if(message.type === 'JOIN') {
        messageElement.classList.add('event-message');
        messageElement.innerHTML = `
            <div class="event-content">
                🌱 ${message.sender} joined the chat
            </div>
        `;
        
        // Add user to connected users
        connectedUsers.add(message.sender);
        updateUsersList();
        
    } else if(message.type === 'LEAVE') {
        messageElement.classList.add('event-message', 'leave');
        messageElement.innerHTML = `
            <div class="event-content">
                👋 ${message.sender} left the chat
            </div>
        `;
        
        // Remove user from connected users
        connectedUsers.delete(message.sender);
        updateUsersList();
        
    } else {
        messageElement.classList.add('chat-message');
        
        // Check if it's own message
        if(message.sender === username) {
            messageElement.classList.add('own-message');
        }
        
        const avatarColor = getAvatarColor(message.sender);
        
        messageElement.innerHTML = `
            <div class="message-header">
                <span class="message-sender" style="color: ${avatarColor}">
                    ${message.sender}
                </span>
                <span class="message-time">${message.timestamp || getCurrentTime()}</span>
            </div>
            <div class="message-content">
                ${escapeHtml(message.content)}
            </div>
        `;
    }
    
    messageArea.appendChild(messageElement);
    messageArea.scrollTop = messageArea.scrollHeight;
}

function updateUsersList() {
    // Clear current list except the current user
    const currentUserItem = usersList.querySelector('.user-item');
    usersList.innerHTML = '';
    usersList.appendChild(currentUserItem);
    
    // Add other connected users
    connectedUsers.forEach(user => {
        if(user !== username) {
            const userItem = document.createElement('div');
            userItem.classList.add('user-item');
            userItem.innerHTML = `
                <span class="user-status"></span>
                <span class="user-name">${user}</span>
            `;
            usersList.appendChild(userItem);
        }
    });
    
    // Update online users count
    const onlineUsersElement = document.querySelector('#online-users');
    if(onlineUsersElement) {
        const count = connectedUsers.size;
        onlineUsersElement.textContent = `${count} ${count === 1 ? 'Gardener' : 'Gardeners'} Online`;
    }
}

function getAvatarColor(messageSender) {
    let hash = 0;
    for (let i = 0; i < messageSender.length; i++) {
        hash = 31 * hash + messageSender.charCodeAt(i);
    }
    const index = Math.abs(hash % colors.length);
    return colors[index];
}

function getCurrentTime() {
    const now = new Date();
    return now.getHours().toString().padStart(2, '0') + ':' + 
           now.getMinutes().toString().padStart(2, '0');
}

function escapeHtml(text) {
    const map = {
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#039;'
    };
    return text.replace(/[&<>"']/g, m => map[m]);
}

function showErrorMessage(message) {
    const errorElement = document.createElement('div');
    errorElement.classList.add('event-message');
    errorElement.innerHTML = `
        <div class="event-content" style="background: #ffebee; color: #c62828;">
            ⚠️ ${message}
        </div>
    `;
    messageArea.appendChild(errorElement);
}

function logout() {
    if(stompClient) {
        stompClient.disconnect();
    }
    localStorage.clear();
    window.location.href = '/';
}

// Event Listeners
usernameForm.addEventListener('submit', connect);
messageForm.addEventListener('submit', sendMessage);

// Handle page unload
window.addEventListener('beforeunload', () => {
    if(stompClient) {
        stompClient.disconnect();
    }
});

// Check if user is logged in
window.addEventListener('DOMContentLoaded', () => {
    const userId = localStorage.getItem('userId');
    if (!userId) {
        window.location.href = '/login';
    }
});

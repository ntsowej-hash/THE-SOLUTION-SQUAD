// Landing Page JavaScript

const API_BASE_URL = 'http://localhost:8080/api';

// Check if user is logged in
window.addEventListener('DOMContentLoaded', () => {
    const userName = localStorage.getItem('userName');
    const userId = localStorage.getItem('userId');
    
    if (!userId) {
        window.location.href = '/login';
        return;
    }
    
    if (userName) {
        document.getElementById('userName').textContent = userName.split(' ')[0];
    }
});

// Logout Function
function logout() {
    localStorage.clear();
    window.location.href = '/';
}

// View Past Layouts
async function viewPastLayouts(event) {
    event.preventDefault();
    
    const userId = localStorage.getItem('userId');
    
    try {
        const response = await fetch(`${API_BASE_URL}/garden/layouts/${userId}`);
        const layouts = await response.json();
        
        if (layouts.length === 0) {
            alert('You have no saved layouts yet. Create your first garden plan!');
            window.location.href = '/dashboard';
            return;
        }
        
        // Display layouts in a modal or new page
        let layoutsHTML = '<h2>Your Saved Garden Layouts</h2><div style="max-width: 800px; margin: 20px auto;">';
        
        layouts.forEach(layout => {
            const date = new Date(layout.createdAt).toLocaleDateString();
            layoutsHTML += `
                <div class="feature-card" style="text-align: left; margin-bottom: 20px;">
                    <h3>${layout.plantName.charAt(0).toUpperCase() + layout.plantName.slice(1)} Garden</h3>
                    <p><strong>Size:</strong> ${layout.length}m × ${layout.width}m</p>
                    <p><strong>Plants:</strong> ${layout.totalPlants} (${layout.rows} rows × ${layout.columns} columns)</p>
                    <p><strong>Created:</strong> ${date}</p>
                </div>
            `;
        });
        
        layoutsHTML += '</div>';
        
        // Create a simple modal
        const modal = document.createElement('div');
        modal.style.cssText = 'position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0,0,0,0.8); z-index: 1000; overflow-y: auto; padding: 20px;';
        modal.innerHTML = `
            <div style="background: white; border-radius: 15px; padding: 40px; max-width: 900px; margin: 40px auto;">
                ${layoutsHTML}
                <button class="btn btn-primary" onclick="this.parentElement.parentElement.remove()">Close</button>
            </div>
        `;
        document.body.appendChild(modal);
        
    } catch (error) {
        console.error('Error fetching layouts:', error);
        alert('Error loading your layouts. Please try again.');
    }
}

// Chat Functionality
function sendMessage() {
    const input = document.getElementById('chatInput');
    const message = input.value.trim();
    
    if (!message) return;
    
    const chatMessages = document.getElementById('chatMessages');
    const currentTime = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
    
    // Add user message
    const userMessage = document.createElement('div');
    userMessage.className = 'chat-message';
    userMessage.innerHTML = `
        <div class="message-user">
            ${message}
            <div class="message-time">${currentTime}</div>
        </div>
    `;
    chatMessages.appendChild(userMessage);
    
    // Clear input
    input.value = '';
    
    // Scroll to bottom
    chatMessages.scrollTop = chatMessages.scrollHeight;
    
    // Simulate bot response
    setTimeout(() => {
        const botResponse = getBotResponse(message);
        const botMessage = document.createElement('div');
        botMessage.className = 'chat-message';
        botMessage.innerHTML = `
            <div class="message-bot">
                ${botResponse}
                <div class="message-time">${currentTime}</div>
            </div>
        `;
        chatMessages.appendChild(botMessage);
        chatMessages.scrollTop = chatMessages.scrollHeight;
    }, 1000);
}

// Simple bot responses
function getBotResponse(message) {
    const lowerMessage = message.toLowerCase();
    
    if (lowerMessage.includes('spacing') || lowerMessage.includes('distance')) {
        return "Plant spacing varies by crop! Tomatoes need 50-60cm, carrots need 10-25cm, and cabbage needs 45cm. What plant are you interested in?";
    } else if (lowerMessage.includes('water')) {
        return "Most vegetables need 1-2 inches of water per week. Water deeply but less frequently to encourage deep root growth. Morning watering is best!";
    } else if (lowerMessage.includes('soil')) {
        return "Good soil is key! Most vegetables prefer well-draining soil with pH 6.0-7.0. Add compost to improve soil structure and nutrients.";
    } else if (lowerMessage.includes('sun') || lowerMessage.includes('light')) {
        return "Most vegetables need 6-8 hours of direct sunlight daily. Leafy greens can tolerate partial shade, while tomatoes and peppers need full sun.";
    } else if (lowerMessage.includes('pest')) {
        return "Common pests include aphids, caterpillars, and beetles. Use companion planting, row covers, and organic sprays. Regular inspection helps catch problems early!";
    } else if (lowerMessage.includes('tomato')) {
        return "Tomatoes love sun and warmth! Plant them 50-60cm apart, provide support, and water consistently. Prune suckers for better fruit production.";
    } else if (lowerMessage.includes('carrot')) {
        return "Carrots need loose, rock-free soil. Plant seeds 10cm apart in rows 25cm apart. Keep soil moist during germination. Harvest in 60-80 days!";
    } else {
        return "That's a great question! For specific plant advice, try our garden calculator. I can help with spacing, watering, soil prep, and pest control. What would you like to know more about?";
    }
}

// Handle Enter key in chat
function handleChatKeyPress(event) {
    if (event.key === 'Enter') {
        sendMessage();
    }
}

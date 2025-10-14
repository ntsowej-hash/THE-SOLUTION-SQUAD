// Dashboard JavaScript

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

// Calculator Form Handler
document.getElementById('calculatorForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const length = parseFloat(document.getElementById('length').value);
    const width = parseFloat(document.getElementById('width').value);
    const plantName = document.getElementById('plantType').value;
    const userId = localStorage.getItem('userId');
    
    if (!plantName) {
        showAlert('Please select a plant type', 'error');
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/garden/calculate`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ length, width, plantName, userId })
        });
        
        if (!response.ok) {
            throw new Error('Calculation failed');
        }
        
        const data = await response.json();
        
        // Display results
        displayResults(data);
        
        // Display recommendations
        displayRecommendations(data.recommendations);
        
        // Display visualization
        displayVisualization(data.rows, data.columns, plantName);
        
        showAlert('Layout calculated successfully!', 'success');
        
        // Scroll to results
        document.getElementById('resultsCard').scrollIntoView({ behavior: 'smooth', block: 'nearest' });
        
    } catch (error) {
        console.error('Error:', error);
        showAlert('An error occurred during calculation. Please try again.', 'error');
    }
});

// Display Results
function displayResults(data) {
    document.getElementById('resultPlant').textContent = data.plantName.charAt(0).toUpperCase() + data.plantName.slice(1);
    document.getElementById('resultRows').textContent = data.rows;
    document.getElementById('resultColumns').textContent = data.columns;
    document.getElementById('resultTotal').textContent = data.totalPlants;
    document.getElementById('resultRowSpacing').textContent = data.rowSpacing + 'm';
    document.getElementById('resultColSpacing').textContent = data.colSpacing + 'm';
    
    document.getElementById('resultsCard').classList.remove('hidden');
}

// Display Recommendations
function displayRecommendations(recommendations) {
    const recommendationsList = document.getElementById('recommendationsList');
    recommendationsList.innerHTML = '';
    
    if (recommendations && recommendations.length > 0) {
        recommendations.forEach((rec, index) => {
            const item = document.createElement('div');
            item.className = 'recommendation-item';
            item.style.animationDelay = `${index * 0.1}s`;
            item.textContent = rec;
            recommendationsList.appendChild(item);
        });
        
        document.getElementById('recommendationsCard').classList.remove('hidden');
    }
}

// Display Visualization
function displayVisualization(rows, columns, plantName) {
    const container = document.getElementById('visualizationContainer');
    
    // Get plant emoji
    const plantEmojis = {
        'spinach': '🌱',
        'carrot': '🥕',
        'cabbage': '🥬',
        'tomato': '🍅',
        'onion': '🧅'
    };
    
    const emoji = plantEmojis[plantName] || '🌱';
    
    // Calculate cell size based on grid dimensions
    const maxCells = 20; // Maximum cells to display for performance
    const displayRows = Math.min(rows, maxCells);
    const displayCols = Math.min(columns, maxCells);
    
    const cellSize = Math.max(30, Math.min(60, 600 / Math.max(displayRows, displayCols)));
    
    // Create grid
    let gridHTML = `
        <div class="garden-grid" style="grid-template-columns: repeat(${displayCols}, ${cellSize}px); grid-template-rows: repeat(${displayRows}, ${cellSize}px);">
    `;
    
    for (let i = 0; i < displayRows * displayCols; i++) {
        const delay = (i * 0.01).toFixed(2);
        gridHTML += `
            <div class="grid-cell" style="animation-delay: ${delay}s; width: ${cellSize}px; height: ${cellSize}px;">
                ${emoji}
            </div>
        `;
    }
    
    gridHTML += '</div>';
    
    if (rows > maxCells || columns > maxCells) {
        gridHTML += `
            <p style="text-align: center; color: #666; margin-top: 15px; font-size: 0.9rem;">
                Showing ${displayRows} × ${displayCols} of ${rows} × ${columns} plants
            </p>
        `;
    }
    
    container.innerHTML = gridHTML;
}

// Download PDF Function
function downloadPDF() {
    const plantName = document.getElementById('resultPlant').textContent;
    const rows = document.getElementById('resultRows').textContent;
    const columns = document.getElementById('resultColumns').textContent;
    const totalPlants = document.getElementById('resultTotal').textContent;
    const rowSpacing = document.getElementById('resultRowSpacing').textContent;
    const colSpacing = document.getElementById('resultColSpacing').textContent;
    
    // Create a simple text representation (in a real app, use a PDF library)
    const pdfContent = `
SMART GARDEN LAYOUT PLANNER
============================

Garden Layout Report
Generated: ${new Date().toLocaleDateString()}

PLANT DETAILS
-------------
Plant Type: ${plantName}
Row Spacing: ${rowSpacing}
Column Spacing: ${colSpacing}

LAYOUT CONFIGURATION
-------------------
Number of Rows: ${rows}
Number of Columns: ${columns}
Total Plants: ${totalPlants}

RECOMMENDATIONS
--------------
${getRecommendationsText()}

---
Smart Garden Planner © 2025
    `.trim();
    
    // Create and download as text file (you can integrate a proper PDF library)
    const blob = new Blob([pdfContent], { type: 'text/plain' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `garden-layout-${plantName.toLowerCase()}-${new Date().getTime()}.txt`;
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    window.URL.revokeObjectURL(url);
    
    showAlert('Layout downloaded successfully!', 'success');
}

function getRecommendationsText() {
    const items = document.querySelectorAll('.recommendation-item');
    let text = '';
    items.forEach((item, index) => {
        text += `${index + 1}. ${item.textContent}\n`;
    });
    return text || 'No recommendations available';
}

// View Past Layouts
async function viewPastLayouts(event) {
    event.preventDefault();
    
    const userId = localStorage.getItem('userId');
    
    try {
        const response = await fetch(`${API_BASE_URL}/garden/layouts/${userId}`);
        const layouts = await response.json();
        
        if (layouts.length === 0) {
            showAlert('You have no saved layouts yet. Create your first garden plan!', 'info');
            return;
        }
        
        // Display layouts in a modal
        let layoutsHTML = '<h2 style="margin-bottom: 20px;">Your Saved Garden Layouts</h2>';
        
        layouts.forEach(layout => {
            const date = new Date(layout.createdAt).toLocaleDateString();
            layoutsHTML += `
                <div class="feature-card" style="text-align: left; margin-bottom: 20px;">
                    <h3>${layout.plantName.charAt(0).toUpperCase() + layout.plantName.slice(1)} Garden</h3>
                    <p><strong>Size:</strong> ${layout.length}m × ${layout.width}m</p>
                    <p><strong>Plants:</strong> ${layout.totalPlants} (${layout.rows} rows × ${layout.columns} columns)</p>
                    <p><strong>Spacing:</strong> ${layout.rowSpacing}m × ${layout.colSpacing}m</p>
                    <p><strong>Created:</strong> ${date}</p>
                </div>
            `;
        });
        
        // Create modal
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
        showAlert('Error loading your layouts. Please try again.', 'error');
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

// Handle Enter key in chat
function handleChatKeyPress(event) {
    if (event.key === 'Enter') {
        sendMessage();
    }
}

// Simple bot responses
function getBotResponse(message) {
    const lowerMessage = message.toLowerCase();
    
    if (lowerMessage.includes('spacing') || lowerMessage.includes('distance')) {
        return "Plant spacing varies by crop! Tomatoes need 50-60cm, carrots need 10-25cm, and cabbage needs 45cm. Use the calculator above to get exact spacing for your garden!";
    } else if (lowerMessage.includes('water')) {
        return "Most vegetables need 1-2 inches of water per week. Water deeply but less frequently to encourage deep root growth. Morning watering is best to prevent disease!";
    } else if (lowerMessage.includes('soil')) {
        return "Good soil is key! Most vegetables prefer well-draining soil with pH 6.0-7.0. Add compost to improve soil structure and nutrients. Test your soil before planting!";
    } else if (lowerMessage.includes('sun') || lowerMessage.includes('light')) {
        return "Most vegetables need 6-8 hours of direct sunlight daily. Leafy greens can tolerate partial shade, while tomatoes and peppers need full sun.";
    } else if (lowerMessage.includes('pest')) {
        return "Common pests include aphids, caterpillars, and beetles. Use companion planting, row covers, and organic sprays. Regular inspection helps catch problems early!";
    } else if (lowerMessage.includes('tomato')) {
        return "Tomatoes love sun and warmth! Plant them 50-60cm apart, provide support with stakes or cages, and water consistently. Prune suckers for better fruit production.";
    } else if (lowerMessage.includes('carrot')) {
        return "Carrots need loose, rock-free soil to grow straight. Plant seeds 10cm apart in rows 25cm apart. Keep soil moist during germination. Harvest in 60-80 days!";
    } else if (lowerMessage.includes('spinach')) {
        return "Spinach grows best in cool weather (15-20°C). Space plants 30cm apart. It prefers partial shade in hot climates. Water regularly and harvest outer leaves first!";
    } else if (lowerMessage.includes('cabbage')) {
        return "Cabbage needs cool weather and full sun. Space plants 45cm apart. Water consistently (1-1.5 inches per week) and watch for cabbage worms. Use row covers if needed!";
    } else if (lowerMessage.includes('onion')) {
        return "Onions prefer full sun and well-drained soil. Space them 10-15cm apart. Water regularly during bulb formation, then stop when tops fall over to cure the bulbs!";
    } else if (lowerMessage.includes('fertilizer') || lowerMessage.includes('feed')) {
        return "Most vegetables benefit from balanced fertilizer (10-10-10). Feed heavy feeders like tomatoes every 2-3 weeks. Leafy greens prefer nitrogen-rich fertilizer.";
    } else if (lowerMessage.includes('companion')) {
        return "Companion planting is great! Tomatoes love basil, carrots pair well with onions, and cabbage benefits from herbs. Avoid planting tomatoes near cabbage family plants!";
    } else {
        return "That's a great question! I can help with plant spacing, watering, soil prep, pest control, and companion planting. Try using the calculator above for specific layout planning. What would you like to know more about?";
    }
}

// Show Alert Function
function showAlert(message, type) {
    const alertContainer = document.getElementById('alertContainer');
    const alertClass = type === 'success' ? 'alert-success' : type === 'info' ? 'alert-info' : 'alert-error';
    
    alertContainer.innerHTML = `
        <div class="alert ${alertClass}">
            ${message}
        </div>
    `;
    
    // Auto-hide after 5 seconds
    setTimeout(() => {
        alertContainer.innerHTML = '';
    }, 5000);
}

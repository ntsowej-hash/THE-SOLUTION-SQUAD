# 🌱 Smart Garden Layout Planner

A modern web application built with Spring Boot and vanilla JavaScript that helps gardeners plan their garden layouts with optimal plant spacing, visualization, and expert recommendations.

## ✨ Features

- **🏠 Beautiful Homepage**: Modern landing page with hero section and feature cards
- **🔐 User Authentication**: Secure login and signup system with forgot password feature
- **🔑 Password Reset**: Email-based password recovery with secure token system
- **📐 Garden Calculator**: Calculate optimal plant spacing based on garden dimensions
- **🌿 Layout Visualization**: Interactive grid visualization of your garden layout
- **💡 Smart Recommendations**: Get personalized gardening tips based on your plants
- **💬 Real-Time Community Chat**: Chat with other gardeners using WebSocket technology
- **🤖 AI Chat Assistant**: Get instant gardening advice from AI bot
- **📂 Save Layouts**: Store and view your past garden plans
- **📄 Export to PDF**: Download your garden layout as a text file
- **🎨 Modern UI/UX**: Beautiful animations, transitions, and hover effects

## 🌾 Supported Plants

- 🌱 Spinach (30cm × 30cm spacing)
- 🥕 Carrot (25cm × 10cm spacing)
- 🥬 Cabbage (45cm × 45cm spacing)
- 🍅 Tomato (50cm × 60cm spacing)
- 🧅 Onion (15cm × 10cm spacing)

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Modern web browser

### Installation

1. **Clone or navigate to the project directory**
   ```bash
   cd Project-70
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and navigate to: `http://localhost:8080`
   - The application will be running on port 8080

### Quick Start

1. **Visit the homepage** at `http://localhost:8080`
2. **Create an account** by clicking "Get Started"
3. **Fill in your details** and sign up
4. **Start planning** your garden by entering dimensions and selecting a plant
5. **View the visualization** and get personalized recommendations
6. **Save your layout** for future reference
7. **Chat with the expert** for gardening advice

## 📁 Project Structure

```
Project-70/
├── src/
│   ├── main/
│   │   ├── java/com/garden/planner/
│   │   │   ├── controller/          # REST API and page controllers
│   │   │   ├── service/             # Business logic
│   │   │   ├── repository/          # Data access layer
│   │   │   ├── model/               # Entity classes
│   │   │   ├── dto/                 # Data transfer objects
│   │   │   └── GardenPlannerApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css    # Modern CSS with animations
│   │       │   └── js/
│   │       │       ├── auth.js      # Authentication logic
│   │       │       ├── landing.js   # Landing page logic
│   │       │       └── dashboard.js # Dashboard logic
│   │       ├── templates/           # HTML pages
│   │       │   ├── index.html       # Homepage
│   │       │   ├── login.html       # Login page
│   │       │   ├── signup.html      # Signup page
│   │       │   ├── landing.html     # User landing page
│   │       │   └── dashboard.html   # Main dashboard
│   │       └── application.properties
├── pom.xml
└── README.md
```

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.2.0** - Application framework
- **Spring WebSocket** - Real-time bidirectional communication
- **STOMP Protocol** - Messaging protocol over WebSocket
- **Spring Data JPA** - Database access
- **H2 Database** - In-memory database
- **Lombok** - Reduce boilerplate code
- **Maven** - Dependency management

### Frontend
- **HTML5** - Structure
- **CSS3** - Styling with animations and transitions
- **Vanilla JavaScript** - Interactivity
- **SockJS** - WebSocket fallback support
- **STOMP.js** - STOMP client for WebSocket
- **Poppins Font** - Modern typography

## 🎨 Design Features

- **Responsive Design**: Works on desktop, tablet, and mobile
- **Smooth Animations**: Fade-in, slide-in, pulse, and float effects
- **Hover Effects**: Interactive cards and buttons
- **Color Palette**: Nature-inspired greens and earth tones
- **Modern UI**: Clean, intuitive interface with excellent UX

## 📊 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Garden Planning
- `POST /api/garden/calculate` - Calculate garden layout
- `GET /api/garden/layouts/{userId}` - Get user's saved layouts
- `GET /api/garden/plants` - Get available plants
- `GET /api/garden/layout/{id}` - Get specific layout by ID

### Pages
- `GET /` - Homepage
- `GET /login` - Login page
- `GET /signup` - Signup page
- `GET /landing` - User landing page
- `GET /dashboard` - Main dashboard

## 💾 Database

The application uses H2 in-memory database with the following tables:

- **users**: User account information
- **garden_layouts**: Saved garden plans

Access H2 Console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:gardendb`
- Username: `sa`
- Password: (leave empty)

## 🌟 Key Features Explained

### Garden Calculator
Enter your garden length and width in meters, select a plant type, and the calculator will determine:
- Number of rows and columns
- Total number of plants
- Optimal spacing between plants
- Visual grid representation

### Recommendations Engine
Based on the selected plant and garden size, the system provides:
- Plant-specific care instructions
- Watering guidelines
- Sunlight requirements
- Pest management tips
- Size-based suggestions

### Real-Time Community Chat
Connect with fellow gardeners in real-time using WebSocket technology:
- **Instant Messaging**: Send and receive messages in real-time
- **User Presence**: See who's online in the community
- **Join/Leave Notifications**: Get notified when users join or leave
- **Color-Coded Messages**: Each user has a unique color for easy identification
- **Responsive Design**: Works seamlessly on all devices
- **Auto-Scroll**: Messages automatically scroll to the latest
- **Typing Indicators**: Visual feedback for active conversations

### AI Chat Assistant
Get instant answers about:
- Plant spacing and layout
- Soil preparation
- Watering schedules
- Pest control
- Companion planting
- Fertilization

## 🔒 Security Note

**Important**: This is a demonstration application. In production:
- Implement proper password hashing (BCrypt)
- Add JWT or session-based authentication
- Use HTTPS
- Implement CSRF protection
- Add input validation and sanitization
- Use environment variables for sensitive data

## 🤝 Contributing

This is a demonstration project. Feel free to fork and modify for your needs!

## 📝 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Created with 🌱 by the Smart Garden Planner Team

## 🙏 Acknowledgments

- Design inspired by modern gardening applications
- Plant spacing data based on standard agricultural practices
- Icons and emojis for visual appeal

---

**Happy Gardening! 🌱🌿🌻**

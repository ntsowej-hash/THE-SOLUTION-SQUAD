#!/bin/bash
# Quick Deployment Script for Linux/Mac

echo "========================================"
echo "Smart Garden Planner - Deployment Script"
echo "========================================"
echo ""

show_menu() {
    echo "Select deployment option:"
    echo "1. Build JAR file"
    echo "2. Run JAR locally"
    echo "3. Build Docker image"
    echo "4. Run with Docker"
    echo "5. Run with Docker Compose"
    echo "6. Deploy to Heroku"
    echo "7. Deploy to AWS Elastic Beanstalk"
    echo "8. Exit"
    echo ""
}

build_jar() {
    echo ""
    echo "Building JAR file..."
    mvn clean package -DskipTests
    echo ""
    echo "JAR file created at: target/smart-garden-planner-1.0.0.jar"
    echo ""
    read -p "Press enter to continue..."
}

run_jar() {
    echo ""
    echo "Running JAR file..."
    java -jar target/smart-garden-planner-1.0.0.jar
}

build_docker() {
    echo ""
    echo "Building Docker image..."
    docker build -t garden-planner:1.0.0 .
    echo ""
    echo "Docker image built successfully!"
    echo ""
    read -p "Press enter to continue..."
}

run_docker() {
    echo ""
    echo "Running Docker container..."
    docker run -p 8080:8080 garden-planner:1.0.0
}

docker_compose_up() {
    echo ""
    echo "Starting with Docker Compose..."
    docker-compose up -d
    echo ""
    echo "Application started! Access at http://localhost:8080"
    echo ""
    echo "To view logs: docker-compose logs -f"
    echo "To stop: docker-compose down"
    echo ""
    read -p "Press enter to continue..."
}

deploy_heroku() {
    echo ""
    echo "Deploying to Heroku..."
    echo ""
    read -p "Enter Heroku app name: " app_name
    echo ""
    echo "Creating Heroku app..."
    heroku create $app_name
    echo ""
    echo "Deploying..."
    git init
    git add .
    git commit -m "Deploy to Heroku"
    heroku git:remote -a $app_name
    git push heroku main
    echo ""
    echo "Opening app..."
    heroku open
    echo ""
    read -p "Press enter to continue..."
}

deploy_aws() {
    echo ""
    echo "Deploying to AWS Elastic Beanstalk..."
    echo ""
    echo "Initializing EB..."
    eb init -p java-21 garden-planner
    echo ""
    echo "Creating environment and deploying..."
    eb create garden-planner-env
    echo ""
    echo "Opening app..."
    eb open
    echo ""
    read -p "Press enter to continue..."
}

while true; do
    show_menu
    read -p "Enter your choice (1-8): " choice
    
    case $choice in
        1) build_jar ;;
        2) run_jar ;;
        3) build_docker ;;
        4) run_docker ;;
        5) docker_compose_up ;;
        6) deploy_heroku ;;
        7) deploy_aws ;;
        8) echo "Goodbye!"; exit 0 ;;
        *) echo "Invalid option. Please try again." ;;
    esac
done

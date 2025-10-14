# 🚀 Deployment Guide - Smart Garden Layout Planner

This guide covers multiple deployment options for your Spring Boot application.

## Table of Contents
1. [JAR File Deployment (Standalone)](#1-jar-file-deployment)
2. [Docker Deployment](#2-docker-deployment)
3. [Cloud Deployment (Heroku)](#3-heroku-deployment)
4. [Cloud Deployment (AWS)](#4-aws-deployment)
5. [Cloud Deployment (Azure)](#5-azure-deployment)
6. [Production Considerations](#production-considerations)

---

## 1. JAR File Deployment (Standalone)

### Build the JAR
```bash
mvn clean package -DskipTests
```

The JAR file will be created at: `target/smart-garden-planner-1.0.0.jar`

### Run the JAR
```bash
java -jar target/smart-garden-planner-1.0.0.jar
```

### Run with Custom Port
```bash
java -jar target/smart-garden-planner-1.0.0.jar --server.port=9090
```

### Run with Production Profile
```bash
java -jar target/smart-garden-planner-1.0.0.jar --spring.profiles.active=prod
```

### Run as Background Service (Linux/Mac)
```bash
nohup java -jar target/smart-garden-planner-1.0.0.jar > app.log 2>&1 &
```

### Run as Windows Service
Use a tool like [WinSW](https://github.com/winsw/winsw) or [NSSM](https://nssm.cc/)

---

## 2. Docker Deployment

### Prerequisites
- Docker installed on your system

### Build and Run with Docker

**Dockerfile** (already created in project root)

Build the Docker image:
```bash
docker build -t garden-planner:1.0.0 .
```

Run the container:
```bash
docker run -p 8080:8080 garden-planner:1.0.0
```

Run with environment variables:
```bash
docker run -p 8080:8080 \
  -e SERVER_PORT=8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  garden-planner:1.0.0
```

### Docker Compose

**docker-compose.yml** (already created in project root)

Start the application:
```bash
docker-compose up -d
```

Stop the application:
```bash
docker-compose down
```

View logs:
```bash
docker-compose logs -f
```

---

## 3. Heroku Deployment

### Prerequisites
- Heroku account
- Heroku CLI installed

### Steps

1. **Login to Heroku**
```bash
heroku login
```

2. **Create a new Heroku app**
```bash
heroku create your-garden-planner
```

3. **Add Procfile** (already created in project root)

4. **Deploy to Heroku**
```bash
git init
git add .
git commit -m "Initial commit"
heroku git:remote -a your-garden-planner
git push heroku main
```

5. **Open your app**
```bash
heroku open
```

6. **View logs**
```bash
heroku logs --tail
```

### Set Environment Variables
```bash
heroku config:set SPRING_PROFILES_ACTIVE=prod
```

---

## 4. AWS Deployment

### Option A: AWS Elastic Beanstalk

1. **Install AWS CLI and EB CLI**
```bash
pip install awsebcli
```

2. **Initialize EB**
```bash
eb init -p java-21 garden-planner
```

3. **Create environment and deploy**
```bash
eb create garden-planner-env
eb deploy
```

4. **Open application**
```bash
eb open
```

### Option B: AWS EC2

1. **Launch EC2 instance** (Amazon Linux 2 or Ubuntu)

2. **SSH into instance**
```bash
ssh -i your-key.pem ec2-user@your-instance-ip
```

3. **Install Java 21**
```bash
sudo yum install java-21-amazon-corretto -y
```

4. **Upload JAR file**
```bash
scp -i your-key.pem target/smart-garden-planner-1.0.0.jar ec2-user@your-instance-ip:~/
```

5. **Run the application**
```bash
nohup java -jar smart-garden-planner-1.0.0.jar > app.log 2>&1 &
```

6. **Configure Security Group** to allow port 8080

### Option C: AWS ECS (Docker)

1. **Push image to ECR**
```bash
aws ecr create-repository --repository-name garden-planner
docker tag garden-planner:1.0.0 YOUR_ECR_URI:latest
docker push YOUR_ECR_URI:latest
```

2. **Create ECS cluster and service** via AWS Console or CLI

---

## 5. Azure Deployment

### Option A: Azure App Service

1. **Install Azure CLI**

2. **Login to Azure**
```bash
az login
```

3. **Create resource group**
```bash
az group create --name garden-planner-rg --location eastus
```

4. **Create App Service plan**
```bash
az appservice plan create --name garden-planner-plan \
  --resource-group garden-planner-rg \
  --sku B1 --is-linux
```

5. **Create web app**
```bash
az webapp create --resource-group garden-planner-rg \
  --plan garden-planner-plan \
  --name your-garden-planner \
  --runtime "JAVA:21-java21"
```

6. **Deploy JAR**
```bash
az webapp deploy --resource-group garden-planner-rg \
  --name your-garden-planner \
  --src-path target/smart-garden-planner-1.0.0.jar \
  --type jar
```

### Option B: Azure Container Instances

```bash
az container create --resource-group garden-planner-rg \
  --name garden-planner \
  --image garden-planner:1.0.0 \
  --dns-name-label garden-planner \
  --ports 8080
```

---

## Production Considerations

### 1. Database Configuration

For production, switch from H2 to a persistent database:

**PostgreSQL** (recommended for production):
```properties
# application-prod.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gardendb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

**MySQL**:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gardendb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

### 2. Security Enhancements

- Implement password hashing (BCrypt)
- Add JWT authentication
- Enable HTTPS/SSL
- Implement CSRF protection
- Use environment variables for sensitive data
- Add rate limiting

### 3. Performance Optimization

- Enable caching
- Configure connection pooling
- Add CDN for static resources
- Enable GZIP compression
- Optimize database queries

### 4. Monitoring & Logging

- Configure Spring Boot Actuator
- Set up application monitoring (New Relic, DataDog)
- Configure centralized logging (ELK stack)
- Set up health checks

### 5. Environment Variables

Create `.env` file (DO NOT commit to git):
```env
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
DATABASE_URL=jdbc:postgresql://localhost:5432/gardendb
DATABASE_USERNAME=your_username
DATABASE_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

### 6. Reverse Proxy (Nginx)

```nginx
server {
    listen 80;
    server_name yourdomain.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

### 7. SSL/HTTPS with Let's Encrypt

```bash
sudo certbot --nginx -d yourdomain.com
```

---

## Quick Deployment Checklist

- [ ] Build JAR file: `mvn clean package`
- [ ] Test JAR locally: `java -jar target/smart-garden-planner-1.0.0.jar`
- [ ] Configure production database
- [ ] Set environment variables
- [ ] Enable HTTPS/SSL
- [ ] Configure firewall/security groups
- [ ] Set up monitoring and logging
- [ ] Configure backup strategy
- [ ] Test all endpoints
- [ ] Set up CI/CD pipeline (optional)

---

## Support

For issues or questions:
- Check application logs
- Review Spring Boot documentation
- Check cloud provider documentation

**Happy Deploying! 🚀**

# 🐳 Docker Setup & Deployment Guide

## Step 1: Install Docker Desktop for Windows

### Download & Install
1. **Download Docker Desktop**:
   - Visit: https://www.docker.com/products/docker-desktop
   - Click "Download for Windows"
   - File size: ~500MB

2. **System Requirements**:
   - Windows 10/11 64-bit (Pro, Enterprise, or Education)
   - WSL 2 feature enabled
   - 4GB RAM minimum (8GB recommended)
   - Virtualization enabled in BIOS

3. **Installation Steps**:
   ```
   1. Run the Docker Desktop Installer.exe
   2. Follow the installation wizard
   3. Enable WSL 2 when prompted (recommended)
   4. Restart your computer when installation completes
   ```

4. **Verify Installation**:
   ```cmd
   docker --version
   docker-compose --version
   ```

### Enable WSL 2 (if not already enabled)
```powershell
# Run as Administrator
wsl --install
wsl --set-default-version 2
```

---

## Step 2: Build Docker Image

Once Docker is installed, open PowerShell/CMD in the project directory:

```cmd
cd c:\Users\Nkany\Desktop\Project-44444\Project-70
docker build -t garden-planner:1.0.0 .
```

**Build time**: ~5-10 minutes (first build)

---

## Step 3: Run Docker Container

### Option A: Simple Run
```cmd
docker run -p 8080:8080 garden-planner:1.0.0
```

### Option B: Run in Background (Detached Mode)
```cmd
docker run -d -p 8080:8080 --name garden-planner-app garden-planner:1.0.0
```

### Option C: Run with Environment Variables
```cmd
docker run -d -p 8080:8080 ^
  -e SERVER_PORT=8080 ^
  -e SPRING_PROFILES_ACTIVE=prod ^
  --name garden-planner-app ^
  garden-planner:1.0.0
```

---

## Step 4: Access Your Application

Open browser: **http://localhost:8080**

---

## Docker Commands Reference

### Container Management
```cmd
# List running containers
docker ps

# List all containers
docker ps -a

# Stop container
docker stop garden-planner-app

# Start container
docker start garden-planner-app

# Remove container
docker rm garden-planner-app

# View logs
docker logs garden-planner-app

# Follow logs (real-time)
docker logs -f garden-planner-app
```

### Image Management
```cmd
# List images
docker images

# Remove image
docker rmi garden-planner:1.0.0

# Rebuild image (no cache)
docker build --no-cache -t garden-planner:1.0.0 .
```

---

## Using Docker Compose (Recommended)

### Start Application
```cmd
docker-compose up -d
```

### Stop Application
```cmd
docker-compose down
```

### View Logs
```cmd
docker-compose logs -f
```

### Rebuild and Restart
```cmd
docker-compose up -d --build
```

---

## Troubleshooting

### Docker Desktop Not Starting
1. Check if Hyper-V is enabled (Windows Features)
2. Check if WSL 2 is installed: `wsl --list --verbose`
3. Restart Docker Desktop service
4. Check Docker Desktop logs

### Port 8080 Already in Use
```cmd
# Find process using port 8080
netstat -ano | findstr :8080

# Stop the process
Stop-Process -Id <PID> -Force

# Or use different port
docker run -p 9090:8080 garden-planner:1.0.0
```

### Build Fails
```cmd
# Clean build
docker system prune -a
docker build --no-cache -t garden-planner:1.0.0 .
```

---

## Docker Image Details

**Base Image**: eclipse-temurin:21-jre-alpine  
**Image Size**: ~300MB (optimized multi-stage build)  
**Security**: Non-root user, minimal attack surface  
**Health Check**: Enabled (checks every 30s)  

---

## Production Deployment

### Push to Docker Hub
```cmd
# Login
docker login

# Tag image
docker tag garden-planner:1.0.0 yourusername/garden-planner:1.0.0

# Push
docker push yourusername/garden-planner:1.0.0
```

### Pull and Run on Any Server
```cmd
docker pull yourusername/garden-planner:1.0.0
docker run -d -p 8080:8080 yourusername/garden-planner:1.0.0
```

---

## Next Steps After Docker Installation

1. ✅ Install Docker Desktop
2. ✅ Restart your computer
3. ✅ Verify installation: `docker --version`
4. ✅ Build image: `docker build -t garden-planner:1.0.0 .`
5. ✅ Run container: `docker run -p 8080:8080 garden-planner:1.0.0`
6. ✅ Access: http://localhost:8080

---

## Quick Reference Card

| Task | Command |
|------|---------|
| Build | `docker build -t garden-planner:1.0.0 .` |
| Run | `docker run -p 8080:8080 garden-planner:1.0.0` |
| Run (background) | `docker run -d -p 8080:8080 --name garden-planner-app garden-planner:1.0.0` |
| Stop | `docker stop garden-planner-app` |
| Start | `docker start garden-planner-app` |
| Logs | `docker logs -f garden-planner-app` |
| Compose Up | `docker-compose up -d` |
| Compose Down | `docker-compose down` |

---

**Ready to containerize! 🐳**

# 🎨 Render Deployment Guide - Smart Garden Planner

## Why Render?

✅ **Free tier available** (750 hours/month)  
✅ **Automatic Java/Spring Boot detection**  
✅ **Free PostgreSQL database**  
✅ **Automatic HTTPS/SSL**  
✅ **Easy GitHub integration**  
✅ **Auto-deploy on git push**  
✅ **Better than Heroku for free tier**  

---

## 🚀 Quick Deployment (5 Minutes)

### Step 1: Create Render Account
1. Visit: **https://render.com**
2. Click **"Get Started"**
3. Sign up with **GitHub** (recommended) or email

### Step 2: Push Your Code to GitHub

If you haven't already:
```bash
cd c:\Users\Nkany\Desktop\Project-44444\Project-70

# Initialize git
git init

# Add all files
git add .

# Commit
git commit -m "Initial commit for Render deployment"

# Create GitHub repository and push
# (Create repo on github.com first, then:)
git remote add origin https://github.com/YOUR_USERNAME/garden-planner.git
git branch -M main
git push -u origin main
```

### Step 3: Deploy on Render

1. **Login to Render Dashboard**: https://dashboard.render.com
2. Click **"New +"** → **"Web Service"**
3. Click **"Connect GitHub"** (if not already connected)
4. Select your **garden-planner** repository
5. Configure the service:

#### Configuration:
- **Name**: `garden-planner` (or your choice)
- **Region**: Choose closest to you
- **Branch**: `main`
- **Root Directory**: Leave blank
- **Runtime**: `Java`
- **Build Command**: `mvn clean install -DskipTests`
- **Start Command**: `java -jar target/smart-garden-planner-1.0.0.jar`
- **Instance Type**: `Free`

6. Click **"Create Web Service"**

### Step 4: Wait for Deployment
- First deployment takes 5-10 minutes
- Render will build and deploy automatically
- You'll get a URL like: `https://garden-planner.onrender.com`

---

## 📁 Required Files (Already Created!)

✅ **pom.xml** - Maven configuration  
✅ **application.properties** - App configuration  
✅ **Procfile** - Optional (Render auto-detects)  

---

## 🔧 Render Configuration File (Optional)

Create `render.yaml` for advanced configuration:

```yaml
services:
  - type: web
    name: garden-planner
    runtime: java
    buildCommand: mvn clean install -DskipTests
    startCommand: java -jar target/smart-garden-planner-1.0.0.jar
    envVars:
      - key: JAVA_VERSION
        value: 21
      - key: MAVEN_VERSION
        value: 3.9
      - key: SERVER_PORT
        value: 8080
    plan: free
```

---

## 🗄️ Add PostgreSQL Database (Recommended for Production)

### Step 1: Create PostgreSQL Database on Render

1. In Render Dashboard, click **"New +"** → **"PostgreSQL"**
2. Configure:
   - **Name**: `garden-planner-db`
   - **Database**: `gardendb`
   - **User**: `gardenuser`
   - **Region**: Same as your web service
   - **Plan**: `Free`
3. Click **"Create Database"**

### Step 2: Connect Database to Your App

1. Go to your **Web Service** in Render
2. Click **"Environment"** tab
3. Add environment variables:
   - `DATABASE_URL`: Copy from PostgreSQL service (Internal Database URL)
   - `SPRING_PROFILES_ACTIVE`: `prod`

### Step 3: Update Application Properties

Your `application-prod.properties` should have:
```properties
spring.datasource.url=${DATABASE_URL}
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

---

## 🌐 Custom Domain (Optional)

1. Go to your Web Service → **"Settings"**
2. Scroll to **"Custom Domain"**
3. Click **"Add Custom Domain"**
4. Follow instructions to configure DNS

---

## 📊 Environment Variables

Set these in Render Dashboard → Your Service → **Environment**:

```
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
DATABASE_URL=<your-postgres-url>
```

---

## 🔄 Auto-Deploy on Git Push

Render automatically deploys when you push to GitHub:

```bash
git add .
git commit -m "Update application"
git push origin main
```

Render will detect the push and redeploy automatically!

---

## 📈 Monitoring & Logs

### View Logs
1. Go to your Web Service in Render
2. Click **"Logs"** tab
3. Real-time logs will appear

### Metrics
1. Click **"Metrics"** tab
2. View CPU, Memory, and Request metrics

---

## 🎯 Render vs Other Platforms

| Feature | Render | Heroku | Netlify |
|---------|--------|--------|---------|
| Java Support | ✅ Yes | ✅ Yes | ❌ No |
| Free Tier | ✅ 750hrs | ⚠️ Limited | ✅ Static only |
| Auto HTTPS | ✅ Yes | ✅ Yes | ✅ Yes |
| PostgreSQL | ✅ Free | 💰 Paid | ❌ No |
| Auto Deploy | ✅ Yes | ✅ Yes | ✅ Yes |
| Build Time | Fast | Medium | N/A |

---

## 🚨 Important Notes

### Free Tier Limitations:
- ⚠️ **Spins down after 15 minutes of inactivity**
- ⚠️ **Cold start takes 30-60 seconds**
- ✅ **750 hours/month free** (enough for testing)
- ✅ **Upgrade to $7/month for always-on**

### Keep Your App Awake (Optional):
Use a service like **UptimeRobot** or **Cron-job.org** to ping your app every 10 minutes:
- URL to ping: `https://your-app.onrender.com`

---

## 🔧 Troubleshooting

### Build Fails
```bash
# Check Java version in logs
# Ensure pom.xml has correct Java version (21)
```

### App Doesn't Start
1. Check logs in Render Dashboard
2. Verify start command is correct
3. Check if port is correctly configured

### Database Connection Issues
1. Verify DATABASE_URL is set correctly
2. Check PostgreSQL service is running
3. Ensure application-prod.properties is configured

---

## 📋 Deployment Checklist

- [ ] Create Render account
- [ ] Push code to GitHub
- [ ] Create Web Service on Render
- [ ] Configure build and start commands
- [ ] Wait for deployment
- [ ] Test your app URL
- [ ] (Optional) Add PostgreSQL database
- [ ] (Optional) Configure custom domain
- [ ] (Optional) Set up monitoring

---

## 🎉 After Deployment

Your app will be live at:
**https://your-app-name.onrender.com**

Test all endpoints:
- Homepage: `https://your-app-name.onrender.com/`
- API: `https://your-app-name.onrender.com/api/garden/plants`
- Login: `https://your-app-name.onrender.com/login`

---

## 💡 Pro Tips

1. **Use PostgreSQL** instead of H2 for production
2. **Enable auto-deploy** from GitHub (default)
3. **Monitor logs** regularly
4. **Upgrade to paid plan** ($7/month) for always-on service
5. **Use environment variables** for sensitive data

---

## 🆘 Need Help?

- **Render Docs**: https://render.com/docs
- **Community**: https://community.render.com
- **Status**: https://status.render.com

---

**Deploy to Render in 5 minutes! 🚀**

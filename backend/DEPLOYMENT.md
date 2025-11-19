# Deployment Guide

This guide will help you deploy the E-Commerce Backend to a free hosting platform.

## Option 1: Railway (Recommended - Free Tier Available)

### Step 1: Sign Up
1. Go to https://railway.app
2. Sign up with GitHub (free tier available)

### Step 2: Create New Project
1. Click "New Project"
2. Select "Deploy from GitHub repo"
3. Connect your repository
4. Select the `backend` folder

### Step 3: Add PostgreSQL Database
1. Click "New" → "Database" → "Add PostgreSQL"
2. Railway will automatically set `DATABASE_URL` environment variable

### Step 4: Configure Environment Variables
1. Go to your service settings
2. Add these environment variables:
   ```
   SPRING_PROFILES_ACTIVE=prod
   RAZORPAY_KEY_ID=your_razorpay_key_id
   RAZORPAY_KEY_SECRET=your_razorpay_key_secret
   ```
3. The `DATABASE_URL` is automatically set by Railway

### Step 5: Deploy
1. Railway will automatically build and deploy
2. Your API will be available at: `https://your-app-name.railway.app`

## Option 2: Render (Free Tier Available)

### Step 1: Sign Up
1. Go to https://render.com
2. Sign up with GitHub

### Step 2: Create Web Service
1. Click "New" → "Web Service"
2. Connect your GitHub repository
3. Select the `backend` folder

### Step 3: Configure Build Settings
- **Build Command**: `mvn clean install`
- **Start Command**: `java -jar target/ecommerce-backend-1.0.0.jar`

### Step 4: Add PostgreSQL Database
1. Click "New" → "PostgreSQL"
2. Render will automatically set `DATABASE_URL`

### Step 5: Set Environment Variables
In your Web Service settings, add:
```
SPRING_PROFILES_ACTIVE=prod
RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret
```

### Step 6: Deploy
1. Click "Create Web Service"
2. Your API will be available at: `https://your-app-name.onrender.com`

## Option 3: Local Development with Docker (Optional)

### Create Dockerfile
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/ecommerce-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Build and Run
```bash
docker build -t ecommerce-backend .
docker run -p 8080:8080 ecommerce-backend
```

## Post-Deployment Checklist

- [ ] API is accessible at the provided URL
- [ ] Database connection is working
- [ ] Razorpay keys are configured
- [ ] CORS is configured for your Android app domain
- [ ] Test a few API endpoints
- [ ] Check logs for any errors

## Updating Your Android App

After deployment, update your Android app's API base URL:

```java
// In your Android app
private static final String BASE_URL = "https://yourn-app-name.railway.app/api";
// or
private static final String BASE_URL = "https://your-app-name.onrender.com/api";
```

## Monitoring

- Railway: Check logs in the dashboard
- Render: Check logs in the dashboard
- Both platforms provide free monitoring and logs

## Troubleshooting

### Database Connection Issues
- Verify `DATABASE_URL` is set correctly
- Check database is running
- Verify credentials

### Payment Issues
- Verify Razorpay keys are correct
- Check Razorpay dashboard for test mode
- Ensure amount is in paise (multiply by 100)

### CORS Issues
- Update `CorsConfig.java` to allow your Android app's domain
- Or use the wildcard `*` for development

## Free Tier Limits

### Railway
- $5 free credit per month
- 500 hours of usage
- 100GB bandwidth

### Render
- Free tier with limitations
- Services sleep after inactivity
- 750 hours per month

Both platforms are sufficient for development and small-scale production!


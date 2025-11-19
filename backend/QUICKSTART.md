# Quick Start Guide

Get your backend running in 5 minutes!

## Prerequisites
- Java 17 installed
- Maven installed
- Razorpay account (free)

## Steps

### 1. Navigate to Backend Directory
```bash
cd backend
```

### 2. Configure Razorpay (Optional for testing)
Edit `src/main/resources/application.properties`:
```properties
razorpay.key.id=YOUR_KEY_ID
razorpay.key.secret=YOUR_KEY_SECRET
```

**Note**: You can run the app without Razorpay keys, but payment features won't work.

### 3. Run the Application
```bash
mvn spring-boot:run
```

### 4. Test the API
Open your browser or use Postman:
```
GET http://localhost:8080/api/products
```

### 5. Access H2 Database Console
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:ecommercedb`
- Username: `sa`
- Password: (empty)

## That's it! 🎉

Your backend is running at `http://localhost:8080`

## Next Steps

1. **Test API Endpoints**: Use Postman or curl
2. **Integrate with Android App**: Update your app's API base URL
3. **Deploy to Production**: See `DEPLOYMENT.md`

## Common Commands

```bash
# Run application
mvn spring-boot:run

# Build JAR file
mvn clean package

# Run JAR file
java -jar target/ecommerce-backend-1.0.0.jar

# Clean build
mvn clean install
```

## Need Help?

- Check `README.md` for detailed documentation
- Check `DEPLOYMENT.md` for deployment instructions
- All code is well-commented - read the comments!


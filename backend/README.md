# E-Commerce Backend API

A Spring Boot REST API backend for an e-commerce mobile application. This backend provides endpoints for user management, product catalog, shopping cart, orders, and payment processing using Razorpay (Indian Rupees).

## Features

- ✅ User registration and authentication
- ✅ Product management (CRUD operations)
- ✅ Shopping cart functionality
- ✅ Order management
- ✅ Payment integration with Razorpay (INR)
- ✅ Account types: Customer, Retailer, Wholesaler
- ✅ Order history tracking
- ✅ CORS enabled for Android app

## Technology Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (development) / PostgreSQL (production)
- **Payment Gateway**: Razorpay (Indian Rupees)
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Razorpay account (free) - [Sign up here](https://razorpay.com)

## Setup Instructions

### 1. Clone and Navigate to Backend

```bash
cd backend
```

### 2. Configure Razorpay

1. Sign up for a free Razorpay account at https://razorpay.com
2. Go to Settings > API Keys
3. Copy your **Key ID** and **Key Secret**
4. Open `src/main/resources/application.properties`
5. Replace the placeholder values:
   ```properties
   razorpay.key.id=YOUR_RAZORPAY_KEY_ID
   razorpay.key.secret=YOUR_RAZORPAY_KEY_SECRET
   ```

### 3. Run the Application

**Using Maven:**
```bash
mvn spring-boot:run
```

**Or build and run:**
```bash
mvn clean install
java -jar target/ecommerce-backend-1.0.0.jar
```

The API will be available at: `http://localhost:8080`

### 4. Access H2 Database Console (Development)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:ecommercedb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Base URL
```
http://localhost:8080/api
```

### User Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/users/register` | Register a new user |
| POST | `/users/login` | User login |
| GET | `/users/{userId}` | Get user by ID |
| PUT | `/users/{userId}` | Update user profile |
| GET | `/users` | Get all users (admin) |

### Product Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/products?sellerId={id}` | Create a product |
| GET | `/products` | Get all products |
| GET | `/products/{productId}` | Get product by ID |
| GET | `/products/search?name={name}` | Search products |
| GET | `/products/seller/{sellerId}` | Get products by seller |
| PUT | `/products/{productId}` | Update product |
| DELETE | `/products/{productId}` | Delete product |

### Cart Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/cart/add` | Add product to cart |
| GET | `/cart/{userId}` | Get user's cart items |
| PUT | `/cart/{cartItemId}` | Update cart item quantity |
| DELETE | `/cart/{cartItemId}?userId={id}` | Remove item from cart |
| GET | `/cart/total/{userId}` | Get cart total amount |

### Order Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/orders/create` | Create order from cart |
| GET | `/orders/{orderId}` | Get order by ID |
| GET | `/orders/user/{userId}` | Get user's order history |
| PUT | `/orders/{orderId}/status` | Update order status |

### Payment Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/payments/create` | Create Razorpay payment order |
| POST | `/payments/verify` | Verify payment |

## Example API Requests

### Register User
```json
POST /api/users/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phone": "9876543210",
  "accountType": "CUSTOMER",
  "address": "123 Main St, City"
}
```

### Create Product
```json
POST /api/products?sellerId=1
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 50000.00,
  "imageUrl": "https://example.com/laptop.jpg",
  "stock": 10
}
```

### Add to Cart
```json
POST /api/cart/add
Content-Type: application/json

{
  "userId": 1,
  "productId": 1,
  "quantity": 2
}
```

### Create Order
```json
POST /api/orders/create
Content-Type: application/json

{
  "userId": 1,
  "deliveryAddress": "123 Main St, City, State, PIN"
}
```

### Create Payment Order
```json
POST /api/payments/create
Content-Type: application/json

{
  "orderId": 1,
  "amount": 100000.00,
  "currency": "INR"
}
```

## Free Hosting Options

### Option 1: Railway (Recommended)
1. Sign up at https://railway.app (free tier available)
2. Connect your GitHub repository
3. Add PostgreSQL database
4. Set environment variables:
   - `DATABASE_URL`
   - `RAZORPAY_KEY_ID`
   - `RAZORPAY_KEY_SECRET`
5. Deploy!

### Option 2: Render
1. Sign up at https://render.com (free tier available)
2. Create a new Web Service
3. Connect your repository
4. Add PostgreSQL database
5. Set environment variables
6. Deploy!

### Option 3: Heroku (Paid now, but alternatives available)
- Similar process to Railway/Render

## Environment Variables for Production

Set these in your hosting platform:

```bash
DATABASE_URL=postgresql://user:password@host:port/database
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password
RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret
```

## Database Schema

The application uses JPA/Hibernate with automatic schema generation. Main entities:

- **User**: User accounts with account types
- **Product**: Products for sale
- **CartItem**: Shopping cart items
- **Order**: Customer orders
- **OrderItem**: Items within an order

## Payment Flow

1. User adds items to cart
2. User creates order from cart
3. Backend creates Razorpay payment order
4. Android app initiates Razorpay payment
5. After payment, Android app calls verify endpoint
6. Backend verifies and updates order status

## Notes

- All amounts are in **Indian Rupees (INR)**
- Password is stored as plain text (NOT recommended for production - use BCrypt)
- CORS is enabled for all origins (restrict in production)
- H2 database is used for development (in-memory)
- PostgreSQL recommended for production

## Testing

Use tools like:
- Postman
- cURL
- Android app (after integration)

## Support

For issues or questions, check the code comments - every method is well-documented!

## License

This project is provided as-is for educational purposes.


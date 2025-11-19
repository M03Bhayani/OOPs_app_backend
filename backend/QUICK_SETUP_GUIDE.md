# Quick Setup Guide: Adding Sample Products to Railway Database

## 🚀 Fastest Way (Recommended)

Use the complete script that creates a seller and products automatically:

```bash
# Connect to Railway database
PGPASSWORD=vPVyKAXuomvzIwLakUXUPqCRZmxHktab psql -h switchyard.proxy.rlwy.net -U postgres -p 44443 -d railway -f create_seller_and_products.sql
```

Or using Railway CLI:
```bash
railway connect Postgres
# Then in psql:
\i create_seller_and_products.sql
```

## 📦 What Gets Created

1. **Demo Seller User** (if doesn't exist):
   - Email: `seller@example.com`
   - Password: `password123`
   - Type: `RETAILER`

2. **20 Sample Products** with:
   - Indian prices (INR)
   - High-quality image URLs from Unsplash
   - Realistic descriptions
   - Stock quantities

## 📱 Products Included

### Electronics (8 products)
- Samsung Galaxy S24 Ultra - ₹1,24,999
- iPhone 15 Pro Max - ₹1,34,900
- OnePlus 12 - ₹64,999
- Sony WH-1000XM5 Headphones - ₹28,990
- MacBook Air M3 - ₹1,14,900
- Dell XPS 15 Laptop - ₹1,49,990
- Samsung 55" QLED TV - ₹89,999
- Nintendo Switch OLED - ₹34,999

### Fashion (4 products)
- Nike Air Max 270 - ₹8,999
- Levi's 501 Jeans - ₹2,999
- Fossil Gen 6 Smartwatch - ₹19,999
- Ray-Ban Aviator Sunglasses - ₹12,999

### Home & Kitchen (4 products)
- Instant Pot Duo - ₹8,999
- Dyson V15 Vacuum - ₹54,990
- Philips Air Fryer - ₹12,999
- IKEA MALM Bed Frame - ₹14,999

### Books & Stationery (2 products)
- Kindle Paperwhite - ₹13,999
- Moleskine Notebook - ₹1,299

### Sports & Fitness (2 products)
- Yoga Mat Premium - ₹1,999
- Adidas Football - ₹2,499
- Fitbit Charge 6 - ₹9,999

## ✅ Verify Setup

After running the script, verify with:

```sql
-- Check seller
SELECT id, name, email, account_type FROM users WHERE email = 'seller@example.com';

-- Check products
SELECT id, name, price, stock FROM products ORDER BY price DESC;

-- Count products
SELECT COUNT(*) as total_products FROM products;
```

## 🔄 Update Your Backend

Make sure your Spring Boot backend is configured to use Railway PostgreSQL:

1. Set environment variables in Railway:
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DATABASE_URL=postgresql://postgres:vPVyKAXuomvzIwLakUXUPqCRZmxHktab@switchyard.proxy.rlwy.net:44443/railway`
   - Or set individually:
     - `DB_USERNAME=postgres`
     - `DB_PASSWORD=vPVyKAXuomvzIwLakUXUPqCRZmxHktab`
     - `JDBC_DATABASE_URL=jdbc:postgresql://switchyard.proxy.rlwy.net:44443/railway`

2. Restart your backend service

## 📱 Test in Android App

1. Run your Android app
2. Navigate to Home fragment
3. Products should load from Railway database
4. Images should display from the URLs

## 🖼️ Image URLs

All products use Unsplash image URLs which are:
- ✅ Publicly accessible
- ✅ High quality
- ✅ Free to use
- ✅ Reliable CDN

For production, consider uploading your own images to:
- AWS S3
- Cloudinary
- Firebase Storage
- Or any CDN service

## 🐛 Troubleshooting

**Problem**: Products not showing in app
- ✅ Check backend is running and connected to Railway DB
- ✅ Verify products exist: `SELECT COUNT(*) FROM products;`
- ✅ Check backend logs for errors
- ✅ Verify `BASE_URL` in Android app matches your backend URL

**Problem**: Images not loading
- ✅ Check internet connection
- ✅ Verify image URLs are accessible
- ✅ Check Android manifest has `INTERNET` permission (already added)
- ✅ Check Glide library is included (already added)

**Problem**: Seller ID error
- ✅ Run `create_seller_and_products.sql` which handles this automatically
- ✅ Or manually check: `SELECT id FROM users WHERE account_type = 'RETAILER';`


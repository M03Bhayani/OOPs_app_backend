# Sample Products for Railway Database

This file contains sample product data with Indian prices (INR) and image URLs that you can insert into your Railway PostgreSQL database.

## How to Use

### Option 1: Using Railway CLI
1. Connect to your Railway database:
   ```bash
   railway connect Postgres
   ```

2. Run the SQL file:
   ```bash
   psql < sample_products.sql
   ```

### Option 2: Using psql directly
```bash
PGPASSWORD=vPVyKAXuomvzIwLakUXUPqCRZmxHktab psql -h switchyard.proxy.rlwy.net -U postgres -p 44443 -d railway -f sample_products.sql
```

### Option 3: Using a Database GUI Tool
1. Connect to your Railway database using any PostgreSQL client (pgAdmin, DBeaver, etc.)
2. Use the connection details:
   - Host: switchyard.proxy.rlwy.net
   - Port: 44443
   - Database: railway
   - Username: postgres
   - Password: vPVyKAXuomvzIwLakUXUPqCRZmxHktab
3. Open and execute the `sample_products.sql` file

## Important Notes

1. **Seller ID**: The SQL file assumes `seller_id = 1` exists. Before running:
   - Check if you have users: `SELECT id, name, email FROM users;`
   - If no users exist, create one first:
     ```sql
     INSERT INTO users (name, email, password, account_type, created_at, updated_at) 
     VALUES ('Demo Seller', 'seller@example.com', 'password123', 'RETAILER', NOW(), NOW());
     ```
   - Update the `seller_id` in `sample_products.sql` to match your actual user ID

2. **Image URLs**: All products use Unsplash image URLs which are publicly accessible. These are placeholder images. For production, you should:
   - Upload product images to a cloud storage service (AWS S3, Cloudinary, etc.)
   - Update the `image_url` column with your actual image URLs

3. **Prices**: All prices are in Indian Rupees (INR)

## Product Categories Included

- **Electronics**: Smartphones, Laptops, Headphones, TVs, Gaming Consoles
- **Fashion**: Shoes, Jeans, Smartwatches, Sunglasses
- **Home & Kitchen**: Pressure Cookers, Vacuum Cleaners, Air Fryers, Furniture
- **Books & Stationery**: E-readers, Notebooks
- **Sports & Fitness**: Yoga Mats, Footballs, Fitness Trackers

## Verifying the Data

After inserting, verify with:
```sql
SELECT id, name, price, stock, image_url FROM products ORDER BY id;
```

## Updating Prices or Stock

To update product information:
```sql
UPDATE products SET price = 99999.00, stock = 100 WHERE name = 'Samsung Galaxy S24 Ultra';
```


-- Complete script to create a seller user and insert sample products
-- Run this file to set up everything at once

-- Step 1: Create a demo seller user (if not exists)
-- Check if user already exists, if not create one
DO $$
DECLARE
    seller_exists INTEGER;
    seller_id_var BIGINT;
BEGIN
    -- Check if demo seller exists
    SELECT COUNT(*) INTO seller_exists FROM users WHERE email = 'seller@example.com';
    
    IF seller_exists = 0 THEN
        -- Create demo seller
        INSERT INTO users (name, email, password, account_type, created_at, updated_at)
        VALUES ('Demo Seller', 'seller@example.com', 'password123', 'RETAILER', NOW(), NOW())
        RETURNING id INTO seller_id_var;
        
        RAISE NOTICE 'Created seller user with ID: %', seller_id_var;
    ELSE
        -- Get existing seller ID
        SELECT id INTO seller_id_var FROM users WHERE email = 'seller@example.com';
        RAISE NOTICE 'Using existing seller user with ID: %', seller_id_var;
    END IF;
    
    -- Step 2: Insert sample products using the seller ID
    INSERT INTO products (name, description, price, image_url, stock, seller_id, created_at, updated_at) VALUES
    ('Samsung Galaxy S24 Ultra', 'Latest flagship smartphone with 200MP camera, Snapdragon 8 Gen 3, 12GB RAM, 256GB storage, and 6.8" Dynamic AMOLED display.', 124999.00, 'https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500&h=500&fit=crop', 50, seller_id_var, NOW(), NOW()),
    ('iPhone 15 Pro Max', 'Apple iPhone 15 Pro Max with A17 Pro chip, 48MP main camera, 256GB storage, and 6.7" Super Retina XDR display.', 134900.00, 'https://images.unsplash.com/photo-1592750475338-74b7bae185ba?w=500&h=500&fit=crop', 30, seller_id_var, NOW(), NOW()),
    ('OnePlus 12', 'Flagship killer with Snapdragon 8 Gen 3, 16GB RAM, 256GB storage, 50MP triple camera, and 100W fast charging.', 64999.00, 'https://images.unsplash.com/photo-1556656793-08538906a9f8?w=500&h=500&fit=crop', 75, seller_id_var, NOW(), NOW()),
    ('Sony WH-1000XM5 Headphones', 'Premium noise-cancelling wireless headphones with 30-hour battery, LDAC support, and exceptional sound quality.', 28990.00, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&h=500&fit=crop', 100, seller_id_var, NOW(), NOW()),
    ('MacBook Air M3', 'Apple MacBook Air with M3 chip, 13-inch Retina display, 8GB RAM, 256GB SSD, and 18-hour battery life.', 114900.00, 'https://images.unsplash.com/photo-1541807084-5c52b6b3adef?w=500&h=500&fit=crop', 25, seller_id_var, NOW(), NOW()),
    ('Dell XPS 15 Laptop', 'Premium laptop with Intel Core i7, 16GB RAM, 512GB SSD, NVIDIA RTX 4050, and 15.6" OLED display.', 149990.00, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500&h=500&fit=crop', 20, seller_id_var, NOW(), NOW()),
    ('Samsung 55" QLED TV', '4K QLED Smart TV with Quantum HDR, Dolby Atmos, and Tizen OS. Perfect for home entertainment.', 89999.00, 'https://images.unsplash.com/photo-1593359677879-a4b92a0a07da?w=500&h=500&fit=crop', 40, seller_id_var, NOW(), NOW()),
    ('Nintendo Switch OLED', 'Gaming console with 7-inch OLED screen, Joy-Con controllers, and 64GB internal storage. Includes Mario Kart 8 Deluxe.', 34999.00, 'https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?w=500&h=500&fit=crop', 60, seller_id_var, NOW(), NOW()),
    ('Nike Air Max 270', 'Comfortable running shoes with Air Max cushioning, breathable mesh upper, and stylish design. Available in multiple colors.', 8999.00, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500&h=500&fit=crop', 120, seller_id_var, NOW(), NOW()),
    ('Levi''s 501 Original Jeans', 'Classic straight-fit jeans in blue denim. Iconic 501 style with button fly and timeless design.', 2999.00, 'https://images.unsplash.com/photo-1542272604-787c3835535d?w=500&h=500&fit=crop', 200, seller_id_var, NOW(), NOW()),
    ('Fossil Gen 6 Smartwatch', 'Smartwatch with Wear OS, heart rate monitor, GPS, and 24-hour battery life. Compatible with Android and iOS.', 19999.00, 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500&h=500&fit=crop', 80, seller_id_var, NOW(), NOW()),
    ('Ray-Ban Aviator Sunglasses', 'Classic aviator sunglasses with UV protection, polarized lenses, and iconic metal frame design.', 12999.00, 'https://images.unsplash.com/photo-1572635196237-14b3f281503f?w=500&h=500&fit=crop', 150, seller_id_var, NOW(), NOW()),
    ('Instant Pot Duo 7-in-1', 'Multi-functional pressure cooker with 7 cooking functions: pressure cook, slow cook, rice cooker, steamer, and more.', 8999.00, 'https://images.unsplash.com/photo-1556910096-6f5e72db6803?w=500&h=500&fit=crop', 90, seller_id_var, NOW(), NOW()),
    ('Dyson V15 Detect Vacuum', 'Cordless vacuum cleaner with laser technology, 60-minute runtime, and advanced filtration system.', 54990.00, 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=500&h=500&fit=crop', 35, seller_id_var, NOW(), NOW()),
    ('Philips Air Fryer XXL', 'Large capacity air fryer with 6.2L basket, rapid air technology, and 7 preset cooking modes. Healthier frying with 90% less oil.', 12999.00, 'https://images.unsplash.com/photo-1556911220-bff31c812dba?w=500&h=500&fit=crop', 70, seller_id_var, NOW(), NOW()),
    ('IKEA MALM Bed Frame', 'Modern bed frame with storage drawers, made from solid wood. Available in queen and king sizes.', 14999.00, 'https://images.unsplash.com/photo-1631889993954-0d8c3e1c8d3e?w=500&h=500&fit=crop', 45, seller_id_var, NOW(), NOW()),
    ('Kindle Paperwhite', 'E-reader with 6.8" glare-free display, adjustable warm light, waterproof design, and 8GB storage for thousands of books.', 13999.00, 'https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=500&h=500&fit=crop', 55, seller_id_var, NOW(), NOW()),
    ('Moleskine Classic Notebook', 'Premium hardcover notebook with 240 pages, acid-free paper, and expandable inner pocket. Perfect for journaling.', 1299.00, 'https://images.unsplash.com/photo-1543002588-bfa74002ed7e?w=500&h=500&fit=crop', 300, seller_id_var, NOW(), NOW()),
    ('Yoga Mat Premium', 'Extra thick 10mm yoga mat with non-slip surface, moisture-wicking technology, and carrying strap. Ideal for all yoga practices.', 1999.00, 'https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=500&h=500&fit=crop', 180, seller_id_var, NOW(), NOW()),
    ('Adidas Football', 'Official size 5 football with high-quality synthetic leather, perfect grip, and durable construction for all weather conditions.', 2499.00, 'https://images.unsplash.com/photo-1431324155629-1a6deb1dec8d?w=500&h=500&fit=crop', 250, seller_id_var, NOW(), NOW()),
    ('Fitbit Charge 6', 'Advanced fitness tracker with built-in GPS, heart rate monitoring, sleep tracking, and 7-day battery life.', 9999.00, 'https://images.unsplash.com/photo-1579586337278-3befd40fd17a?w=500&h=500&fit=crop', 95, seller_id_var, NOW(), NOW())
    ON CONFLICT DO NOTHING;
    
    RAISE NOTICE 'Sample products inserted successfully!';
END $$;

-- Verify the data
SELECT 'Total products: ' || COUNT(*) FROM products;
SELECT 'Seller user: ' || name || ' (ID: ' || id || ')' FROM users WHERE email = 'seller@example.com';


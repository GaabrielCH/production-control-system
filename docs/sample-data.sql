-- Production Control System - Sample Data
-- This script creates sample data for testing the application

-- Insert Raw Materials
INSERT INTO raw_materials (id, name, stock_quantity) VALUES 
(1, 'Wood', 1000.00),
(2, 'Steel', 500.00),
(3, 'Plastic', 750.00),
(4, 'Aluminum', 300.00),
(5, 'Rubber', 200.00);

-- Insert Products
INSERT INTO products (id, name, value) VALUES
(1, 'Chair', 150.00),
(2, 'Table', 250.00),
(3, 'Desk', 350.00),
(4, 'Cabinet', 400.00);

-- Associate Raw Materials with Products

-- Chair: 10 Wood, 2 Steel
INSERT INTO product_raw_materials (product_id, raw_material_id, quantity_required) VALUES
(1, 1, 10.00),
(1, 2, 2.00);

-- Table: 20 Wood, 5 Steel
INSERT INTO product_raw_materials (product_id, raw_material_id, quantity_required) VALUES
(2, 1, 20.00),
(2, 2, 5.00);

-- Desk: 25 Wood, 8 Steel, 3 Plastic
INSERT INTO product_raw_materials (product_id, raw_material_id, quantity_required) VALUES
(3, 1, 25.00),
(3, 2, 8.00),
(3, 3, 3.00);

-- Cabinet: 30 Wood, 10 Steel, 5 Plastic, 2 Aluminum
INSERT INTO product_raw_materials (product_id, raw_material_id, quantity_required) VALUES
(4, 1, 30.00),
(4, 2, 10.00),
(4, 3, 5.00),
(4, 4, 2.00);

-- Reset sequences (PostgreSQL)
SELECT setval('raw_materials_id_seq', (SELECT MAX(id) FROM raw_materials));
SELECT setval('products_id_seq', (SELECT MAX(id) FROM products));
SELECT setval('product_raw_materials_id_seq', (SELECT MAX(id) FROM product_raw_materials));

-- Expected Production Suggestion based on this data:
-- 1. Cabinet (highest value $400): Can produce 33 units (limited by Wood: 1000/30 = 33)
--    Uses: 990 Wood, 330 Steel, 165 Plastic, 66 Aluminum
-- 2. Remaining materials: 10 Wood, 170 Steel, 585 Plastic, 234 Aluminum
-- 3. No other products can be produced with remaining materials (not enough Wood)
-- Total Value: 33 × $400 = $13,200

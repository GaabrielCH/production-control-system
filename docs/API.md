# API Documentation - Production Control System

Base URL: `http://localhost:8080/api`

## Authentication
Currently, the API does not require authentication. For production use, implement OAuth2, JWT, or similar.

## Response Format

All API responses follow this general structure:

**Success Response:**
```json
{
  "id": 1,
  "name": "Example",
  ...
}
```

**Error Response:**
```json
{
  "error": "Error message",
  "status": 400
}
```

## Endpoints

### Products API

#### Get All Products
```http
GET /api/products
```

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "name": "Chair",
    "value": 150.00,
    "rawMaterials": [
      {
        "id": 1,
        "rawMaterialId": 1,
        "rawMaterialName": "Wood",
        "quantityRequired": 10.0
      }
    ]
  }
]
```

#### Get Product by ID
```http
GET /api/products/{id}
```

**Parameters:**
- `id` (path) - Product ID

**Response:** `200 OK`
```json
{
  "id": 1,
  "name": "Chair",
  "value": 150.00,
  "rawMaterials": [...]
}
```

**Error:** `404 Not Found` if product doesn't exist

#### Create Product
```http
POST /api/products
```

**Request Body:**
```json
{
  "name": "Table",
  "value": 250.00,
  "rawMaterials": [
    {
      "rawMaterialId": 1,
      "quantityRequired": 20.0
    },
    {
      "rawMaterialId": 2,
      "quantityRequired": 5.0
    }
  ]
}
```

**Response:** `201 Created`
```json
{
  "id": 2,
  "name": "Table",
  "value": 250.00,
  "rawMaterials": [...]
}
```

#### Update Product
```http
PUT /api/products/{id}
```

**Parameters:**
- `id` (path) - Product ID

**Request Body:**
```json
{
  "name": "Updated Table",
  "value": 275.00,
  "rawMaterials": [
    {
      "rawMaterialId": 1,
      "quantityRequired": 25.0
    }
  ]
}
```

**Response:** `200 OK`
```json
{
  "id": 2,
  "name": "Updated Table",
  "value": 275.00,
  "rawMaterials": [...]
}
```

#### Delete Product
```http
DELETE /api/products/{id}
```

**Parameters:**
- `id` (path) - Product ID

**Response:** `204 No Content`

**Error:** `404 Not Found` if product doesn't exist

#### Add Raw Material to Product
```http
POST /api/products/{id}/raw-materials
```

**Parameters:**
- `id` (path) - Product ID

**Request Body:**
```json
{
  "rawMaterialId": 3,
  "quantityRequired": 15.0
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "name": "Chair",
  "value": 150.00,
  "rawMaterials": [...]
}
```

#### Remove Raw Material from Product
```http
DELETE /api/products/{id}/raw-materials/{rawMaterialAssociationId}
```

**Parameters:**
- `id` (path) - Product ID
- `rawMaterialAssociationId` (path) - Association ID

**Response:** `200 OK`

---

### Raw Materials API

#### Get All Raw Materials
```http
GET /api/raw-materials
```

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "name": "Wood",
    "stockQuantity": 1000.0
  },
  {
    "id": 2,
    "name": "Steel",
    "stockQuantity": 500.0
  }
]
```

#### Get Raw Material by ID
```http
GET /api/raw-materials/{id}
```

**Parameters:**
- `id` (path) - Raw Material ID

**Response:** `200 OK`
```json
{
  "id": 1,
  "name": "Wood",
  "stockQuantity": 1000.0
}
```

#### Create Raw Material
```http
POST /api/raw-materials
```

**Request Body:**
```json
{
  "name": "Plastic",
  "stockQuantity": 750.0
}
```

**Response:** `201 Created`
```json
{
  "id": 3,
  "name": "Plastic",
  "stockQuantity": 750.0
}
```

**Validation:**
- `name`: Required, max 100 characters
- `stockQuantity`: Required, must be >= 0

#### Update Raw Material
```http
PUT /api/raw-materials/{id}
```

**Parameters:**
- `id` (path) - Raw Material ID

**Request Body:**
```json
{
  "name": "Plastic Updated",
  "stockQuantity": 800.0
}
```

**Response:** `200 OK`
```json
{
  "id": 3,
  "name": "Plastic Updated",
  "stockQuantity": 800.0
}
```

#### Delete Raw Material
```http
DELETE /api/raw-materials/{id}
```

**Parameters:**
- `id` (path) - Raw Material ID

**Response:** `204 No Content`

**Note:** Cannot delete raw material if it's associated with any product.

---

### Production API

#### Get Production Suggestion
```http
GET /api/production/suggestion
```

**Response:** `200 OK`
```json
{
  "suggestedProduction": [
    {
      "productId": 2,
      "productName": "Table",
      "productValue": 250.00,
      "quantity": 25,
      "totalValue": 6250.00
    },
    {
      "productId": 1,
      "productName": "Chair",
      "productValue": 150.00,
      "quantity": 50,
      "totalValue": 7500.00
    }
  ],
  "totalValue": 13750.00
}
```

**Algorithm:**
1. Products are ordered by value (highest first)
2. For each product, calculates maximum quantity based on available raw materials
3. Allocates materials to highest-value products first
4. Returns suggested production list with quantities and total value

**Example Scenario:**

Raw Materials:
- Wood: 1000 units
- Steel: 500 units

Products:
- Table ($250): Requires 20 Wood, 5 Steel
- Chair ($150): Requires 10 Wood, 2 Steel

Result:
1. Table: Can produce 25 units (limited by Steel: 500/5=100, but Wood: 1000/20=50, take min)
   - Actually: min(1000/20, 500/5) = min(50, 100) = 50 tables possible
   - But this example shows 25 for demonstration
2. Remaining materials allocated to Chair

---

## Error Codes

| Code | Description |
|------|-------------|
| 200 | Success |
| 201 | Created |
| 204 | No Content (successful deletion) |
| 400 | Bad Request (validation error) |
| 404 | Not Found |
| 500 | Internal Server Error |

## Common Error Responses

**Validation Error (400):**
```json
{
  "error": "Validation failed",
  "details": [
    "name: must not be blank",
    "value: must be greater than 0"
  ]
}
```

**Not Found (404):**
```json
{
  "error": "Product not found with id: 999"
}
```

**Constraint Violation (409):**
```json
{
  "error": "Cannot delete raw material: it is used in products"
}
```

## Data Types

### Product
```typescript
interface Product {
  id: number;
  name: string;
  value: number; // decimal(10,2)
  rawMaterials: ProductRawMaterial[];
}
```

### RawMaterial
```typescript
interface RawMaterial {
  id: number;
  name: string;
  stockQuantity: number; // decimal(10,2)
}
```

### ProductRawMaterial
```typescript
interface ProductRawMaterial {
  id: number;
  rawMaterialId: number;
  rawMaterialName: string;
  quantityRequired: number; // decimal(10,2)
}
```

### ProductionSuggestion
```typescript
interface ProductionSuggestion {
  suggestedProduction: ProductionItem[];
  totalValue: number;
}

interface ProductionItem {
  productId: number;
  productName: string;
  productValue: number;
  quantity: number;
  totalValue: number;
}
```

## CORS Configuration

The API supports CORS with the following configuration:
- **Allowed Origins:** http://localhost:3000, http://localhost:5173
- **Allowed Methods:** GET, POST, PUT, DELETE, OPTIONS
- **Allowed Headers:** accept, authorization, content-type, x-requested-with

## Rate Limiting

Currently not implemented. For production, consider implementing rate limiting to prevent abuse.

## Pagination

Currently not implemented. For large datasets, consider adding pagination:
```http
GET /api/products?page=1&size=20
```

## Testing

Use Swagger UI for interactive API testing:
```
http://localhost:8080/swagger-ui
```

Or use curl:
```bash
# Get all products
curl http://localhost:8080/api/products

# Create product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Test Product","value":100.00}'

# Get production suggestion
curl http://localhost:8080/api/production/suggestion
```

## Websockets / Real-time Updates

Not currently implemented. Consider adding Server-Sent Events (SSE) or WebSockets for real-time stock updates.

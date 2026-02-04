# System Architecture - Production Control System

## Overview

The Production Control System follows a modern three-tier architecture with clear separation of concerns, implementing best practices for web application development.

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                         Client Layer                         │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              Web Browser (Chrome/Firefox/Edge)          │ │
│  │                    React 18 Application                 │ │
│  │  ┌──────────────────────────────────────────────────┐  │ │
│  │  │  Components  │  Pages  │  Redux Store  │  Router │  │ │
│  │  └──────────────────────────────────────────────────┘  │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ HTTP/REST (JSON)
                              │
┌─────────────────────────────────────────────────────────────┐
│                      Application Layer                       │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              Quarkus REST API (Java 17)                │ │
│  │  ┌──────────────────────────────────────────────────┐  │ │
│  │  │  Resources  │  Services  │  Repositories         │  │ │
│  │  └──────────────────────────────────────────────────┘  │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ JDBC
                              │
┌─────────────────────────────────────────────────────────────┐
│                         Data Layer                           │
│  ┌────────────────────────────────────────────────────────┐ │
│  │     PostgreSQL / MySQL / Oracle Database               │ │
│  │  ┌──────────────────────────────────────────────────┐  │ │
│  │  │  products  │  raw_materials  │  associations     │  │ │
│  │  └──────────────────────────────────────────────────┘  │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

## Frontend Architecture

### Technology Stack
- **Framework:** React 18.2
- **State Management:** Redux Toolkit
- **Routing:** React Router v6
- **HTTP Client:** Axios
- **Build Tool:** Vite
- **Testing:** Vitest (unit), Cypress (E2E)

### Directory Structure
```
frontend/
├── src/
│   ├── components/         # Reusable React components
│   │   ├── ProductForm.jsx
│   │   └── RawMaterialForm.jsx
│   ├── pages/              # Page-level components
│   │   ├── Products.jsx
│   │   ├── RawMaterials.jsx
│   │   └── ProductionSuggestion.jsx
│   ├── store/              # Redux configuration
│   │   ├── store.js
│   │   └── slices/         # Redux slices
│   │       ├── productsSlice.js
│   │       ├── rawMaterialsSlice.js
│   │       └── productionSlice.js
│   ├── services/           # API communication
│   │   └── api.js
│   ├── App.jsx             # Main app component
│   ├── main.jsx            # Entry point
│   └── index.css           # Global styles
├── cypress/                # E2E tests
│   └── e2e/
├── public/                 # Static assets
└── package.json
```

### Data Flow (Redux Pattern)

```
┌──────────┐      ┌─────────┐      ┌─────────┐      ┌──────────┐
│Component │─────▶│ Action  │─────▶│Reducer  │─────▶│   Store  │
└──────────┘      └─────────┘      └─────────┘      └──────────┘
      ▲                                                    │
      │                                                    │
      └────────────────────────────────────────────────────┘
                        Subscribe
```

### Key Frontend Features

1. **Component-Based Architecture**
   - Modular, reusable components
   - Separation of concerns (presentation vs. container)
   - Props-based communication

2. **State Management**
   - Centralized Redux store
   - Async thunks for API calls
   - Immutable state updates

3. **Responsive Design**
   - Mobile-first CSS
   - Flexible grid layouts
   - Media queries for breakpoints

4. **Error Handling**
   - Try-catch blocks in async operations
   - User-friendly error messages
   - Loading states during API calls

## Backend Architecture

### Technology Stack
- **Framework:** Quarkus 3.6.4
- **Language:** Java 17
- **ORM:** Hibernate with Panache
- **Database:** PostgreSQL (primary), MySQL, Oracle (supported)
- **API Documentation:** OpenAPI/Swagger
- **Testing:** JUnit 5, REST Assured

### Directory Structure
```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/autoflex/
│   │   │   ├── model/              # Entity classes
│   │   │   │   ├── Product.java
│   │   │   │   ├── RawMaterial.java
│   │   │   │   └── ProductRawMaterial.java
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   │   ├── ProductDTO.java
│   │   │   │   ├── RawMaterialDTO.java
│   │   │   │   └── ProductionSuggestionDTO.java
│   │   │   ├── repository/         # Data access layer
│   │   │   │   ├── ProductRepository.java
│   │   │   │   └── RawMaterialRepository.java
│   │   │   ├── service/            # Business logic
│   │   │   │   ├── ProductService.java
│   │   │   │   ├── RawMaterialService.java
│   │   │   │   └── ProductionService.java
│   │   │   └── resource/           # REST endpoints
│   │   │       ├── ProductResource.java
│   │   │       ├── RawMaterialResource.java
│   │   │       └── ProductionResource.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                       # Unit and integration tests
└── pom.xml
```

### Layered Architecture

```
┌─────────────────────────────────────────┐
│         Resource Layer (REST)            │
│  - HTTP request/response handling        │
│  - Input validation                      │
│  - API documentation                     │
└─────────────────────────────────────────┘
                    │
                    ▼
┌─────────────────────────────────────────┐
│          Service Layer                   │
│  - Business logic                        │
│  - Transaction management                │
│  - DTO conversions                       │
└─────────────────────────────────────────┘
                    │
                    ▼
┌─────────────────────────────────────────┐
│        Repository Layer                  │
│  - Data access operations                │
│  - Query methods                         │
│  - Entity management                     │
└─────────────────────────────────────────┘
                    │
                    ▼
┌─────────────────────────────────────────┐
│          Database Layer                  │
│  - PostgreSQL / MySQL / Oracle           │
└─────────────────────────────────────────┘
```

### Design Patterns Used

1. **Repository Pattern**
   - Abstracts data access logic
   - Provides clean API for data operations
   - Example: `ProductRepository extends PanacheRepository<Product>`

2. **Data Transfer Object (DTO)**
   - Separates internal entities from API contracts
   - Prevents over-fetching
   - Example: `ProductDTO` vs `Product` entity

3. **Dependency Injection**
   - Loose coupling between components
   - Easier testing with mocks
   - Example: `@Inject ProductService`

4. **Service Layer Pattern**
   - Encapsulates business logic
   - Reusable across different resources
   - Transaction boundaries

## Database Schema

### Entity Relationship Diagram

```
┌─────────────────┐
│    products     │
├─────────────────┤
│ id (PK)         │─┐
│ name            │ │
│ value           │ │
└─────────────────┘ │
                    │
                    │ 1:N
                    │
                    │
┌─────────────────┼───────────────────────────────┐
│                 │  product_raw_materials         │
│                 │  ├─────────────────────────────┤
│                 └─▶│ id (PK)                     │
│                    │ product_id (FK)             │
│                 ┌──│ raw_material_id (FK)        │
│                 │  │ quantity_required           │
│                 │  └─────────────────────────────┘
│                 │
│                 │ N:1
│                 │
│                 │
│  ┌──────────────┘
│  │  raw_materials
│  │  ├──────────────────┐
│  └─▶│ id (PK)          │
│     │ name             │
│     │ stock_quantity   │
│     └──────────────────┘
```

### Relationships
- Product 1:N ProductRawMaterial (One product can have many raw materials)
- RawMaterial 1:N ProductRawMaterial (One raw material can be used in many products)

## Business Logic: Production Suggestion Algorithm

### Algorithm Flow

```
1. Fetch all products ordered by value (DESC)
   ┌────────────────────────────────────┐
   │ Products: [Expensive → Cheap]      │
   └────────────────────────────────────┘
                  │
                  ▼
2. Initialize available raw materials map
   ┌────────────────────────────────────┐
   │ Available: {Wood: 1000, Steel: 500}│
   └────────────────────────────────────┘
                  │
                  ▼
3. For each product (highest value first):
   ┌────────────────────────────────────┐
   │ Calculate max producible quantity  │
   │ = min(available / required)        │
   └────────────────────────────────────┘
                  │
                  ▼
4. If quantity > 0:
   ┌────────────────────────────────────┐
   │ - Add to suggestion list           │
   │ - Deduct materials from available  │
   └────────────────────────────────────┘
                  │
                  ▼
5. Continue to next product with remaining materials
                  │
                  ▼
6. Return suggestion with total value
```

### Example Calculation

**Initial State:**
- Wood: 1000 units
- Steel: 500 units

**Products:**
1. Table ($250): Needs 20 Wood, 5 Steel
2. Chair ($150): Needs 10 Wood, 2 Steel

**Calculation:**
1. Table: min(1000/20, 500/5) = min(50, 100) = 50 units
   - Value: 50 × $250 = $12,500
   - Remaining: Wood=0, Steel=250

2. Chair: min(0/10, 250/2) = min(0, 125) = 0 units
   - Cannot produce (no wood)

**Result:**
- Suggested: 50 Tables
- Total Value: $12,500

## API Design

### RESTful Principles

1. **Resource-Based URLs**
   - `/api/products` - Product collection
   - `/api/products/{id}` - Specific product
   - `/api/production/suggestion` - Production calculation

2. **HTTP Methods**
   - GET - Retrieve resources
   - POST - Create resources
   - PUT - Update resources
   - DELETE - Remove resources

3. **Status Codes**
   - 200 OK - Successful GET/PUT
   - 201 Created - Successful POST
   - 204 No Content - Successful DELETE
   - 404 Not Found - Resource doesn't exist
   - 400 Bad Request - Validation error

4. **JSON Format**
   - Consistent field naming (camelCase)
   - Clear error messages
   - Proper data types

## Security Considerations

### Current Implementation
- CORS configured for development
- No authentication/authorization (MVP)

### Production Recommendations
1. **Authentication**
   - JWT tokens
   - OAuth2/OIDC integration
   - Session management

2. **Authorization**
   - Role-based access control (RBAC)
   - Permission-based restrictions
   - Resource-level security

3. **Data Protection**
   - Input validation
   - SQL injection prevention (Panache handles)
   - XSS protection
   - HTTPS/TLS encryption

4. **API Security**
   - Rate limiting
   - API keys
   - Request throttling

## Performance Optimization

### Backend
- Hibernate second-level caching
- Query optimization with Panache
- Connection pooling
- Lazy loading for relationships

### Frontend
- Code splitting with React.lazy()
- Memoization with useMemo/useCallback
- Virtual scrolling for large lists
- Image optimization

### Database
- Proper indexing on foreign keys
- Query optimization
- Connection pooling
- Read replicas for scaling

## Scalability

### Horizontal Scaling
- Stateless backend (can run multiple instances)
- Load balancer in front of API
- Database read replicas

### Vertical Scaling
- Increase server resources
- Optimize queries
- Caching layer (Redis)

## Monitoring & Logging

### Backend
- Quarkus health checks (`/q/health`)
- Metrics endpoint (`/q/metrics`)
- Structured logging

### Frontend
- Error boundaries
- Browser console logging
- Performance monitoring

### Production Setup
- APM tools (New Relic, DataDog)
- Log aggregation (ELK stack)
- Alerting system

## Deployment Architecture

```
┌─────────────────────────────────────────────────────┐
│                   Load Balancer                      │
└─────────────────────────────────────────────────────┘
                       │
        ┌──────────────┴──────────────┐
        │                             │
┌───────▼────────┐            ┌───────▼────────┐
│  Frontend      │            │  Frontend      │
│  (Nginx)       │            │  (Nginx)       │
└────────────────┘            └────────────────┘
        │                             │
        └──────────────┬──────────────┘
                       │
        ┌──────────────▼──────────────┐
        │       API Gateway            │
        └──────────────┬──────────────┘
                       │
        ┌──────────────┴──────────────┐
        │                             │
┌───────▼────────┐            ┌───────▼────────┐
│  Backend API   │            │  Backend API   │
│  (Quarkus)     │            │  (Quarkus)     │
└────────────────┘            └────────────────┘
        │                             │
        └──────────────┬──────────────┘
                       │
        ┌──────────────▼──────────────┐
        │     Database Cluster         │
        │  ┌────────┐    ┌────────┐   │
        │  │ Primary│───▶│ Replica│   │
        │  └────────┘    └────────┘   │
        └─────────────────────────────┘
```

## Testing Strategy

### Backend Tests
- **Unit Tests:** Service layer logic
- **Integration Tests:** Repository operations
- **API Tests:** REST endpoint validation

### Frontend Tests
- **Unit Tests:** Component logic (Vitest)
- **Integration Tests:** Redux store operations
- **E2E Tests:** User workflows (Cypress)

### Test Coverage Goals
- Backend: >80% code coverage
- Frontend: >70% code coverage
- Critical paths: 100% coverage

## Future Enhancements

1. **Authentication & Authorization**
2. **Advanced Reporting**
3. **Real-time Notifications**
4. **Batch Production Processing**
5. **Inventory Forecasting**
6. **Multi-warehouse Support**
7. **Barcode/QR Integration**
8. **Mobile Application**
9. **GraphQL API Option**
10. **Microservices Architecture**

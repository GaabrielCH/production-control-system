# Production Control System

A comprehensive web-based production control system for managing products, raw materials, and production planning.

## 📋 Overview

This system allows industries to:
- Manage product catalog with pricing
- Track raw material inventory
- Associate raw materials with products
- Calculate optimal production suggestions based on available stock
- Maximize production value automatically

## 🏗️ Architecture

The system follows a modern architecture with separated concerns:

### Backend (API)
- **Framework**: Quarkus (Java 17)
- **Database**: PostgreSQL (supports MySQL and Oracle)
- **Architecture**: RESTful API with Panache ORM
- **Documentation**: Swagger/OpenAPI available at `/swagger-ui`

### Frontend
- **Framework**: React 18
- **State Management**: Redux Toolkit
- **Routing**: React Router v6
- **Styling**: Responsive CSS with mobile-first approach
- **Build Tool**: Vite

## 🚀 Features

### Products Management (RF001, RF005)
- Create, read, update, and delete products
- Set product name and value
- Associate raw materials with required quantities
- View all products in a responsive grid layout

### Raw Materials Management (RF002, RF006)
- CRUD operations for raw materials
- Track stock quantities
- Visual indicators for low stock
- Table view with sorting capabilities

### Production Planning (RF003, RF004, RF007, RF008)
- Automatic production suggestion calculation
- Prioritization by product value (highest first)
- Real-time stock consideration
- Display of producible quantities
- Total production value calculation

## 🛠️ Technologies

### Backend
- **Quarkus** 3.6.4
- **Hibernate ORM with Panache**
- **PostgreSQL** / MySQL / Oracle support
- **RESTEasy Reactive**
- **OpenAPI/Swagger**
- **JUnit 5** for testing
- **REST Assured** for API testing

### Frontend
- **React** 18.2
- **Redux Toolkit** for state management
- **Axios** for API communication
- **React Router** for navigation
- **React Icons** for UI icons
- **Vite** as build tool
- **Vitest** for unit testing
- **Cypress** for E2E testing

## 📦 Installation & Setup

### Prerequisites
- Java 17 or higher
- Node.js 18 or higher
- PostgreSQL 12 or higher (or MySQL/Oracle)
- Maven 3.8+

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Configure database in `src/main/resources/application.properties`:
```properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=your_username
quarkus.datasource.password=your_password
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/production_control
```

3. Run the application:
```bash
./mvnw quarkus:dev
```

The API will be available at `http://localhost:8080`
Swagger UI at `http://localhost:8080/swagger-ui`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start development server:
```bash
npm run dev
```

The application will be available at `http://localhost:3000`

## 🧪 Testing

### Backend Tests

Run unit tests:
```bash
cd backend
./mvnw test
```

### Frontend Tests

Run unit tests:
```bash
cd frontend
npm test
```

Run Cypress E2E tests:
```bash
npm run cypress:open  # Interactive mode
npm run cypress:run   # Headless mode
```

## 📚 API Documentation

### Products API
- `GET /api/products` - List all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product
- `POST /api/products/{id}/raw-materials` - Add raw material to product
- `DELETE /api/products/{id}/raw-materials/{associationId}` - Remove raw material

### Raw Materials API
- `GET /api/raw-materials` - List all raw materials
- `GET /api/raw-materials/{id}` - Get raw material by ID
- `POST /api/raw-materials` - Create new raw material
- `PUT /api/raw-materials/{id}` - Update raw material
- `DELETE /api/raw-materials/{id}` - Delete raw material

### Production API
- `GET /api/production/suggestion` - Get production suggestion

## 📱 Responsive Design

The application is fully responsive and works on:
- Desktop (1200px+)
- Tablet (768px - 1199px)
- Mobile (< 768px)

## 🔐 Production Build

### Backend
```bash
cd backend
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

### Frontend
```bash
cd frontend
npm run build
npm run preview
```

## 📊 Database Schema

### Tables

**products**
- id (PK)
- name
- value

**raw_materials**
- id (PK)
- name
- stock_quantity

**product_raw_materials**
- id (PK)
- product_id (FK)
- raw_material_id (FK)
- quantity_required

## 🎯 Business Logic

The production suggestion algorithm:
1. Retrieves all products ordered by value (descending)
2. For each product, calculates maximum producible quantity based on available raw materials
3. Allocates raw materials to highest-value products first
4. Returns list of suggested production with quantities and total value

## 👥 Contributing

This is a test project for Autoflex. For questions or issues, please contact the development team.

## 📄 License

Proprietary - Autoflex Test Project

## ✅ Requirements Compliance

### Non-Functional Requirements
- ✅ RNF001: Web platform (Chrome, Firefox, Edge compatible)
- ✅ RNF002: API architecture (separated backend/frontend)
- ✅ RNF003: Responsive frontend
- ✅ RNF004: RDBMS persistence (PostgreSQL/MySQL/Oracle)
- ✅ RNF005: Backend with Quarkus framework
- ✅ RNF006: Frontend with React and Redux
- ✅ RNF007: English language in code and database

### Functional Requirements
- ✅ RF001: Backend CRUD for products
- ✅ RF002: Backend CRUD for raw materials
- ✅ RF003: Backend CRUD for product-raw material associations
- ✅ RF004: Backend production suggestion calculation
- ✅ RF005: Frontend UI for products management
- ✅ RF006: Frontend UI for raw materials management
- ✅ RF007: Frontend UI for raw material associations
- ✅ RF008: Frontend UI for production suggestions

### Desirable Features
- ✅ Unit tests for backend
- ✅ Unit tests for frontend
- ✅ Integration tests with Cypress

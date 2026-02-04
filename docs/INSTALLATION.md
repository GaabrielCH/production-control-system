# Installation Guide - Production Control System

## System Requirements

### Minimum Requirements
- **OS**: Windows 10, macOS 10.15+, or Linux (Ubuntu 20.04+)
- **Java**: OpenJDK 17 or higher
- **Node.js**: v18.0.0 or higher
- **Database**: PostgreSQL 12+ (or MySQL 8+, Oracle 19c+)
- **RAM**: 4GB minimum, 8GB recommended
- **Disk Space**: 2GB free space

### Recommended Tools
- **IDE**: IntelliJ IDEA, VS Code, or Eclipse
- **API Testing**: Postman or Insomnia
- **Git**: Latest version

## Step-by-Step Installation

### 1. Database Setup

#### PostgreSQL (Recommended)

**Install PostgreSQL:**
```bash
# Ubuntu/Debian
sudo apt-get update
sudo apt-get install postgresql postgresql-contrib

# macOS (Homebrew)
brew install postgresql@14

# Windows
# Download installer from https://www.postgresql.org/download/windows/
```

**Create Database:**
```bash
# Connect to PostgreSQL
sudo -u postgres psql

# Create database and user
CREATE DATABASE production_control;
CREATE USER prod_user WITH ENCRYPTED PASSWORD 'prod_pass';
GRANT ALL PRIVILEGES ON DATABASE production_control TO prod_user;
\q
```

#### MySQL (Alternative)

```bash
# Install MySQL
sudo apt-get install mysql-server

# Create database
mysql -u root -p
CREATE DATABASE production_control;
CREATE USER 'prod_user'@'localhost' IDENTIFIED BY 'prod_pass';
GRANT ALL PRIVILEGES ON production_control.* TO 'prod_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

### 2. Backend Installation

**Navigate to backend directory:**
```bash
cd production-control-system/backend
```

**Configure Database Connection:**

Edit `src/main/resources/application.properties`:

For PostgreSQL:
```properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=prod_user
quarkus.datasource.password=prod_pass
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/production_control
```

For MySQL:
```properties
quarkus.datasource.db-kind=mysql
quarkus.datasource.username=prod_user
quarkus.datasource.password=prod_pass
quarkus.datasource.jdbc.url=jdbc:mysql://localhost:3306/production_control
```

**Build and Run:**

Development mode (with live reload):
```bash
./mvnw quarkus:dev
```

Production build:
```bash
./mvnw clean package
java -jar target/quarkus-app/quarkus-run.jar
```

**Verify Backend:**
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui
- Health Check: http://localhost:8080/q/health

### 3. Frontend Installation

**Navigate to frontend directory:**
```bash
cd production-control-system/frontend
```

**Install Dependencies:**
```bash
npm install
```

**Configure API URL (Optional):**

Create `.env` file:
```env
VITE_API_URL=http://localhost:8080/api
```

**Run Development Server:**
```bash
npm run dev
```

**Build for Production:**
```bash
npm run build
npm run preview
```

**Verify Frontend:**
- Application: http://localhost:3000

## 4. Running Tests

### Backend Tests

```bash
cd backend
./mvnw test
```

Expected output:
```
[INFO] Tests run: X, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Frontend Unit Tests

```bash
cd frontend
npm test
```

### Frontend E2E Tests (Cypress)

Ensure both backend and frontend are running, then:

```bash
cd frontend
npm run cypress:open  # Interactive mode
# OR
npm run cypress:run   # Headless mode
```

## 5. Troubleshooting

### Backend Issues

**Port 8080 already in use:**
```properties
# In application.properties
quarkus.http.port=8081
```

**Database connection failed:**
- Verify database is running: `sudo systemctl status postgresql`
- Check credentials in application.properties
- Ensure database exists: `psql -U postgres -l`

**Maven build failed:**
```bash
# Clean and rebuild
./mvnw clean install -DskipTests
```

### Frontend Issues

**Port 3000 already in use:**
```bash
# In package.json, modify dev script:
"dev": "vite --port 3001"
```

**API connection refused:**
- Verify backend is running on port 8080
- Check CORS configuration
- Ensure API_URL is correct in .env

**npm install fails:**
```bash
# Clear cache and reinstall
rm -rf node_modules package-lock.json
npm cache clean --force
npm install
```

## 6. Initial Data Setup

You can populate the database with sample data through the UI:

1. **Create Raw Materials:**
   - Navigate to "Raw Materials"
   - Add materials like: Steel (1000 units), Plastic (500 units), Wood (750 units)

2. **Create Products:**
   - Navigate to "Products"
   - Create products and associate raw materials
   - Example: Chair - Value: $150, requires 10 units of Wood

3. **View Production Suggestion:**
   - Navigate to "Production"
   - System will calculate optimal production

## 7. Production Deployment

### Backend

**Build native executable (optional, requires GraalVM):**
```bash
./mvnw package -Pnative
```

**Run with Docker:**
```bash
docker build -f src/main/docker/Dockerfile.jvm -t production-control-api .
docker run -i --rm -p 8080:8080 production-control-api
```

### Frontend

**Build optimized production bundle:**
```bash
npm run build
```

**Serve with nginx:**
```nginx
server {
    listen 80;
    server_name your-domain.com;
    root /path/to/production-control-system/frontend/dist;
    
    location / {
        try_files $uri $uri/ /index.html;
    }
    
    location /api {
        proxy_pass http://localhost:8080;
    }
}
```

## 8. Environment Variables

### Backend
Set via environment or application.properties:
- `QUARKUS_DATASOURCE_JDBC_URL`
- `QUARKUS_DATASOURCE_USERNAME`
- `QUARKUS_DATASOURCE_PASSWORD`
- `QUARKUS_HTTP_PORT`

### Frontend
Set in `.env` file:
- `VITE_API_URL` - Backend API URL

## 9. Security Considerations

For production deployment:
1. Change default database credentials
2. Enable HTTPS/TLS
3. Configure CORS properly
4. Add authentication/authorization
5. Use environment-specific configuration files
6. Set up database backups
7. Enable API rate limiting

## Support

For issues or questions:
1. Check logs: `backend/target/quarkus.log` and browser console
2. Review Swagger documentation: http://localhost:8080/swagger-ui
3. Verify all requirements are met
4. Check database connectivity

## Quick Start Summary

```bash
# Terminal 1 - Backend
cd backend
./mvnw quarkus:dev

# Terminal 2 - Frontend
cd frontend
npm install
npm run dev

# Open browser
# http://localhost:3000
```

That's it! The system should now be running locally.

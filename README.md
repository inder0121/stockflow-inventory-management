# StockFlow Inventory Management System

StockFlow is a secure warehouse inventory management web application developed by CodeCrafters for CPAN-228 – Web Application Development at Humber Polytechnic.

The application allows users to manage inventory products, search and filter records, view inventory statistics, track stock movements and access different features based on their assigned roles.

## Team Members

| Team Member | Deliverable 2 Contribution | Deliverable 3 Contribution |
|---|---|---|
| Abhinass Singh | Role-Based Authorization and Security | Pending team update |
| Harpreet Kaur | User Registration and Authentication | Inventory Microservice |
| Inderjeet Singh Gharu | Admin Dashboard and Management | Pending team update |

## Deliverable 1 Features

- Product creation, viewing, editing and deletion
- Product search by name and SKU
- Filtering by brand and category
- Sorting and pagination
- Inventory statistics dashboard
- Product catalog and product details
- Database integration using Spring Data JPA
- Responsive web interface

## Deliverable 2 Features

### Authentication

- User registration and login
- Secure password hashing using BCrypt
- Database-based authentication
- Custom user details service
- Login validation and error messages
- Secure logout

### Role-Based Authorization

The application supports three user roles:

| Feature | ADMIN | STAFF | VIEWER |
|---|---|---|---|
| Public pages | Yes | Yes | Yes |
| Product catalog | Yes | Yes | Yes |
| Inventory dashboard | Yes | Yes | No |
| Create products | Yes | Yes | No |
| Edit products | Yes | Yes | No |
| Delete products | Yes | No | No |
| Admin dashboard | Yes | No | No |
| Manage user accounts | Yes | No | No |

### Admin Dashboard

- Administrator-only dashboard
- Real-time product and user statistics
- User role distribution
- Active and disabled account statistics
- Product management interface
- Product editing and deletion
- User account management
- User role modification
- Enable and disable user accounts
- Protection against disabling or removing personal administrator access
- Responsive admin interface
- Role-based navigation

## Deliverable 3 Features

### Inventory Microservice

Developed by Harpreet Kaur.

The Inventory Microservice is an independent Spring Boot application responsible for managing inventory movements. It maintains incoming and outgoing stock records using a separate H2 database.

### Implemented Features

- Independent Spring Boot microservice
- Separate application running on port 8081
- REST API for inventory management
- Stock IN operations
- Stock OUT operations
- Inventory movement history
- Inventory quantity validation
- Separate H2 database
- Automatic sample data initialization
- Inventory movement date and description
- Repository, service and controller architecture
- Database verification of available stock balances

### Microservice Architecture

The StockFlow application contains the main web application and an independent inventory microservice.

| Application | Port | Responsibility |
|---|---|---|
| StockFlow Main Application | 8080 | Product management, authentication and administration |
| Inventory Microservice | 8081 | Inventory movements and stock tracking |

The inventory microservice uses its own database independently of the main application database.

### Inventory REST API

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /api/inventory | Retrieve inventory movement records |
| POST | /api/inventory | Create a new inventory movement |

### Example Inventory Request

```json
{
    "productId": 1,
    "productName": "Laptop",
    "movementType": "IN",
    "quantity": 20,
    "description": "New stock received"
}
```

The movement type represents incoming or outgoing stock. Inventory quantities must be positive.

### Inventory Database Configuration

| Configuration | Value |
|---|---|
| Database | H2 In-Memory Database |
| H2 Console | http://localhost:8081/h2-console |
| JDBC URL | jdbc:h2:mem:inventorydb |
| Username | sa |
| Password | Empty |
| Table | INVENTORY_MOVEMENTS |

The inventory database uses in-memory storage for development and demonstration purposes.

### Inventory Stock Verification

Available stock is calculated by subtracting outgoing stock from incoming stock.

Available Stock = Total Stock IN - Total Stock OUT

The following results were verified during manual testing:

| Product | Stock IN | Stock OUT | Available Stock |
|---|---:|---:|---:|
| Laptop | 120 | 35 | 85 |
| Wireless Mouse | 150 | 40 | 110 |
| Keyboard | 80 | 20 | 60 |
| Monitor | 50 | 15 | 35 |
| USB Cable | 200 | 60 | 140 |
| Total | 600 | 170 | 430 |

## Technologies Used

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring REST API
- Spring Data JPA
- Hibernate
- Thymeleaf
- Jakarta Validation
- H2 Database
- Bootstrap
- HTML5
- CSS3
- JavaScript
- Maven
- JUnit
- Git and GitHub

## Project Structure

### Main Application

```text
src/
├── main/
│   ├── java/com/stockflow/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       ├── static/
│       ├── templates/
│       │   ├── admin/
│       │   └── fragments/
│       └── application.properties
└── test/
```

### Inventory Microservice

```text
inventory-service/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/stockflow/inventory/
    │   │   ├── config/
    │   │   ├── controller/
    │   │   ├── model/
    │   │   ├── repository/
    │   │   ├── service/
    │   │   └── InventoryServiceApplication.java
    │   └── resources/
    │       └── application.properties
    └── test/
```

## How to Run the Application

### Requirements

- Java JDK 21 or compatible later version
- Git
- VS Code or IntelliJ IDEA
- Maven Wrapper

### 1. Clone the Repository

```bash
git clone https://github.com/inder0121/stockflow-inventory-management.git
cd stockflow-inventory-management
```

### 2. Configure Local Test Accounts

In Windows PowerShell, set the following environment variables using your own secure passwords:

```powershell
$env:STOCKFLOW_ADMIN_PASSWORD = "your-admin-password"
$env:STOCKFLOW_STAFF_PASSWORD = "your-staff-password"
$env:STOCKFLOW_VIEWER_PASSWORD = "your-viewer-password"
```

These environment variables initialize the default accounts when they do not already exist.

### 3. Start the Main Application

```powershell
.\mvnw.cmd spring-boot:run
```

Open the main application:

http://localhost:8080

### 4. Start the Inventory Microservice

Open a separate terminal in the root project directory and run:

```powershell
.\mvnw.cmd -f inventory-service/pom.xml spring-boot:run
```

Open the inventory REST API:

http://localhost:8081/api/inventory

### 5. Access the Inventory Database

Open the H2 Console:

http://localhost:8081/h2-console

Enter the following information:

- JDBC URL: jdbc:h2:mem:inventorydb
- Username: sa
- Password: Leave empty

Run the following SQL query to retrieve inventory movements:

```sql
SELECT * FROM INVENTORY_MOVEMENTS;
```

## Application Routes

| Page | URL |
|---|---|
| Home | / |
| About | /about |
| Features | /features |
| Login | /login |
| Registration | /register |
| Product Catalog | /catalog |
| Product Management | /products |
| Inventory Dashboard | /inventory/dashboard |
| Admin Dashboard | /admin/dashboard |
| Admin Product Management | /admin/products |
| Admin User Management | /admin/users |

## Testing

### Main Application Testing

Run the automated tests using:

```powershell
.\mvnw.cmd clean test
```

### Deliverable 2 Test Results

| Result | Count |
|---|---|
| Total Tests | 40 |
| Passed | 40 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

Build Status: SUCCESS

### Inventory Microservice Testing

Run the microservice tests using:

```powershell
.\mvnw.cmd -f inventory-service/pom.xml clean test
```

### Deliverable 3 Manual Test Results

| Test Scenario | Result |
|---|---|
| Microservice compilation | Passed |
| Microservice startup | Passed |
| REST API GET request | Passed |
| REST API POST request | Passed |
| Stock IN operation | Passed |
| Stock OUT operation | Passed |
| Negative quantity validation | Passed |
| H2 database connection | Passed |
| Inventory record verification | Passed |
| Available stock calculation | Passed |

The inventory microservice was successfully compiled and manually tested. Automated application context test: 1 test passed, 0 failures, 0 errors and 0 skipped. Maven build completed successfully.
## Security Features

### Main Application

- BCrypt password hashing
- Database-based user authentication
- Role-based access control
- Protected administrator routes
- CSRF protection
- Restricted product deletion
- Secure account management
- Password configuration through environment variables

### Inventory Microservice

- Inventory quantity validation
- Rejection of negative quantities
- Separate database configuration
- Layered application architecture

The H2 Console is intended for local development and testing. Microservice authentication and authorization should be verified before production deployment.

## Development Workflow

The project uses Git and GitHub for version control, individual feature branches, incremental commits, team collaboration and pull requests.

Each team member develops their assigned functionality in a separate feature branch before integrating it into the main project.

## Academic Information

- Institution: Humber Polytechnic
- Program: Computer Programming
- Course: CPAN-228 – Web Application Development
- Team: CodeCrafters
- Project: StockFlow Inventory Management System
- Deliverables: 1, 2 and 3

---

Developed by Abhinass Singh, Harpreet Kaur and Inderjeet Singh Gharu.

# StockFlow Inventory Management System

StockFlow is a secure warehouse inventory management web application developed by CodeCrafters for CPAN-228 – Web Application Development at Humber Polytechnic.

The application allows users to manage inventory products, search and filter records, view inventory statistics, track stock movements and access different features based on their assigned roles.

## Team Members

| Team Member | Deliverable 2 Contribution | Deliverable 3 Contribution |
|---|---|---|
| Abhinass Singh | Role-Based Authorization and Security | RestTemplate Integration, Live Inventory Dashboard, Stock Movement UI and Error Handling |
| Harpreet Kaur | User Registration and Authentication | Inventory Microservice |
| Inderjeet Singh Gharu | Admin Dashboard and Management | Admin inventory analytics, catalog navigation fixes and sample product initialization |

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
| Live Inventory Dashboard | Yes | Yes | No |
| Record Stock IN | Yes | Yes | No |
| Record Stock OUT | Yes | Yes | No |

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

#### Implemented Features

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

### Live Inventory Integration

Developed by Abhinass Singh.

The Live Inventory dashboard connects the main StockFlow application with the independent Inventory Microservice using RestTemplate.

The integration allows authorized users to retrieve inventory information and submit stock movements directly from the main web application.

#### Implemented Features

- RestTemplate configuration for REST API communication
- Connection and read timeout configuration
- Inventory movement DTO
- Inventory summary DTO
- Dedicated Live Inventory dashboard
- Live inventory retrieval using REST GET requests
- Stock IN submission using REST POST requests
- Stock OUT submission using REST POST requests
- Inventory summary calculations
- Total product calculations
- Total incoming stock calculations
- Total outgoing stock calculations
- Available stock calculations
- Inventory movement history
- Microservice online and offline indicators
- Graceful handling of microservice connection failures
- Stock movement input validation
- Success and error messages
- Role-based access for ADMIN and STAFF
- Live Inventory navigation link
- Profile dropdown quick access
- Responsive Bootstrap and Thymeleaf interface

### Admin Inventory Analytics and Catalog Improvements

Developed by Inderjeet Singh Gharu.

- Admin inventory analytics integration with the microservice.
- Product-level stock balances and stock status reporting.
- Low-stock and out-of-stock product counts.
- Sample catalog products for demonstration.
- Role-appropriate catalog navigation and improved product details interface.

### Main Application Integration Files

| File | Responsibility |
|---|---|
| RestTemplateConfig.java | REST communication configuration |
| InventoryMovementDTO.java | Inventory movement data transfer |
| InventorySummaryDTO.java | Inventory summary data transfer |
| InventoryMicroserviceService.java | REST API requests and calculations |
| LiveInventoryController.java | Dashboard and stock movement handling |
| live-inventory.html | Live inventory user interface |
| SecurityConfig.java | Role-based route protection |
| navbar.html | Live Inventory navigation |
| application.properties | Microservice URL configuration |

### Microservice Architecture

The StockFlow application contains the main web application and an independent inventory microservice.

| Application | Port | Responsibility |
|---|---|---|
| StockFlow Main Application | 8080 | Product management, authentication, administration and live inventory interface |
| Inventory Microservice | 8081 | Inventory movements and stock tracking |

The inventory microservice uses its own database independently of the main application database.

The main application communicates with the inventory microservice using RestTemplate and HTTP requests.

### Architecture Diagram

```text
                    StockFlow Users
                           |
                           v
                Main Web Application
                    localhost:8080
                           |
          +----------------+----------------+
          |                |                |
     Authentication     Products       Live Inventory
          |                |                |
          v                v                v
       Main Application Database      RestTemplate
                                            |
                                            v
                                    REST API Requests
                                       GET / POST
                                            |
                                            v
                                    Inventory Service
                                      localhost:8081
                                            |
                                            v
                                    Inventory Database
                                       H2 Database
```

### Inventory REST API

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /api/inventory | Retrieve inventory movement records |
| POST | /api/inventory | Create a new inventory movement |
| GET | /api/inventory/analytics | Retrieve aggregate and per-product stock analytics |

The analytics endpoint returns total products, movement count, incoming stock, outgoing stock, available stock, low-stock and out-of-stock counts, and per-product stock summaries.

A recorded analytics response after manual testing contained 5 products, 12 movements, 605 incoming units, 180 outgoing units, 425 available units, 1 low-stock product and 0 out-of-stock products.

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

### RestTemplate Configuration

The main application uses RestTemplate to communicate with the inventory microservice.

The inventory service URL is configured in the main application's application.properties file:

```properties
inventory.service.url=http://localhost:8081/api/inventory
```

Connection timeout: 3000 milliseconds.

Read timeout: 5000 milliseconds.

These timeouts help prevent the main application from waiting indefinitely when the inventory microservice is unavailable.

### Microservice Error Handling

The Live Inventory dashboard is designed to handle communication failures gracefully.

When the microservice is available:

- Inventory records are retrieved.
- Inventory statistics are calculated.
- The online status indicator is displayed.
- Authorized users can submit stock movements.

When the microservice is unavailable:

- An offline warning is displayed.
- Inventory statistics are marked as unavailable.
- The stock movement form is disabled.
- The main application remains accessible.
- Users can retry after the microservice becomes available.

REST communication exceptions are handled by the main application to prevent unexpected application errors.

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

Inventory records may reset when the microservice is restarted.

### Inventory Stock Verification

Available stock is calculated by subtracting outgoing stock from incoming stock.

```text
Available Stock = Total Stock IN - Total Stock OUT
```

The following values represent the initial sample inventory data:

| Product | Stock IN | Stock OUT | Available Stock |
|---|---:|---:|---:|
| Laptop | 100 | 25 | 75 |
| Wireless Mouse | 150 | 40 | 110 |
| Keyboard | 80 | 20 | 60 |
| Monitor | 50 | 15 | 35 |
| USB Cable | 200 | 60 | 140 |
| Total | 580 | 160 | 420 |

The following results were previously recorded during manual microservice testing:

| Product | Stock IN | Stock OUT | Available Stock |
|---|---:|---:|---:|
| Laptop | 120 | 35 | 85 |
| Wireless Mouse | 150 | 40 | 110 |
| Keyboard | 80 | 20 | 60 |
| Monitor | 50 | 15 | 35 |
| USB Cable | 200 | 60 | 140 |
| Total | 600 | 170 | 430 |

### Live Inventory Dashboard

The Live Inventory dashboard displays four summary cards:

- Total Products
- Total Stock IN
- Total Stock OUT
- Available Stock

The dashboard also provides an inventory movement form containing:

- Product ID
- Product Name
- Movement Type
- Quantity
- Description

The inventory movement history displays:

- Movement ID
- Product ID
- Product Name
- Movement Type
- Quantity
- Description
- Movement Date

Access to the dashboard is restricted to ADMIN and STAFF users.

## Technologies Used

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring REST API
- RestTemplate
- Spring Data JPA
- Hibernate
- Thymeleaf
- Jakarta Validation
- H2 Database
- Bootstrap
- Bootstrap Icons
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
│   │   │   ├── RestTemplateConfig.java
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   └── LiveInventoryController.java
│   │   ├── dto/
│   │   │   ├── InventoryMovementDTO.java
│   │   │   └── InventorySummaryDTO.java
│   │   ├── model/
│   │   ├── repository/
│   │   └── service/
│   │       └── InventoryMicroserviceService.java
│   └── resources/
│       ├── static/
│       ├── templates/
│       │   ├── admin/
│       │   ├── fragments/
│       │   │   └── navbar.html
│       │   └── live-inventory.html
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
- Web browser
- Available ports 8080 and 8081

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

Do not commit real account passwords to GitHub.

### 3. Start the Main Application

In the terminal containing the environment variables, run:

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

Both applications must remain running to use the complete Live Inventory functionality.

### 5. Access the Live Inventory Dashboard

1. Open the main StockFlow application.
2. Log in using an ADMIN or STAFF account.
3. Select Live Inventory from the navigation bar.
4. Check the microservice connection status.
5. View inventory statistics and movement records.
6. Submit Stock IN or Stock OUT movements.

Direct dashboard URL:

http://localhost:8080/inventory/live

### 6. Access the Inventory Database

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
| Live Inventory Dashboard | /inventory/live |
| Submit Stock Movement (POST) | /inventory/live/movement |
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

These results were recorded during Deliverable 2 testing.

### Inventory Microservice Testing

Run the microservice tests using:

```powershell
.\mvnw.cmd -f inventory-service/pom.xml clean test
```

### Deliverable 3 Microservice Manual Test Results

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

The inventory microservice was successfully compiled and manually tested during its development.

Previously recorded automated application context test results:

| Result | Count |
|---|---|
| Total Tests | 1 |
| Passed | 1 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

Build Status: SUCCESS

### Main Application Integration Testing

The following table records the current integration testing status for Deliverable 3.

| Test Scenario | Expected Result | Status |
|---|---|---|
| Main application startup | Application runs on port 8080 | Passed |
| Microservice startup | Service runs on port 8081 | Passed |
| REST API GET request | Inventory records returned | Passed |
| Sample data initialization | Initial inventory records available | Passed |
| Live Inventory dashboard | Inventory records displayed | Pending verification |
| Stock IN through main application | Stock increases | Pending verification |
| Stock OUT through main application | Stock decreases | Pending verification |
| Invalid quantity submission | Invalid input rejected | Pending verification |
| Microservice offline handling | Warning displayed and form disabled | Passed |
| Microservice recovery | Inventory data displayed again | Pending verification |
| ADMIN access | Full inventory access | Pending verification |
| STAFF access | Inventory management access | Pending verification |
| VIEWER product restriction | Access denied | Passed |
| VIEWER live inventory restriction | Access denied | Passed |
| VIEWER catalog access | Five sample products displayed | Passed |
| Product details | Laptop details displayed | Passed |
| Analytics API | Aggregate and per-product stock data returned | Passed |
| Negative quantity via REST API | HTTP 400 Bad Request | Passed |
| Main application regression tests | Existing features remain operational | Pending verification |

Final combined-branch automated test results, product identity consistency across databases, and remaining pending integration checks must be verified before claiming complete test coverage.

### Offline Recovery Testing Procedure

1. Start both Spring Boot applications.
2. Open the Live Inventory dashboard.
3. Stop the inventory microservice.
4. Refresh the Live Inventory dashboard.
5. Verify that an offline warning is displayed.
6. Verify that stock movement submission is disabled.
7. Verify that other main application pages remain accessible.
8. Restart the inventory microservice.
9. Refresh the dashboard and verify that inventory data returns.

### Stock Movement Testing Procedure

1. Log in using an ADMIN or STAFF account.
2. Open the Live Inventory dashboard.
3. Record the current available stock.
4. Submit a valid Stock IN movement.
5. Verify that the available stock increases.
6. Submit a valid Stock OUT movement.
7. Verify that the available stock decreases.
8. Verify that both movements appear in the REST API response.
9. Attempt to submit an invalid quantity.
10. Verify that the invalid movement is rejected.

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
- Protected Live Inventory dashboard
- Protected stock movement submission
- Role-based navigation visibility

### Inventory Microservice

- Inventory quantity validation
- Rejection of negative quantities
- Separate database configuration
- Layered application architecture

The H2 Console is intended for local development and testing.

Microservice authentication, authorization and advanced stock validation should be verified before production deployment.

## Troubleshooting

### Port 8081 Already in Use

Check whether another process is using port 8081:

```powershell
netstat -ano | findstr :8081
```

If the inventory microservice is already running, use the existing instance or stop it before restarting.

Verify the process identity before terminating any process.

### Microservice Offline

If the Live Inventory dashboard displays an offline warning:

- Confirm that the inventory microservice is running.
- Confirm that port 8081 is available.
- Verify the inventory service URL in application.properties.
- Check the microservice terminal for errors.
- Restart the microservice if necessary.

### Access Denied

The Live Inventory dashboard is restricted to ADMIN and STAFF accounts.

VIEWER accounts are permitted to browse the product catalog but cannot manage inventory.

## Development Workflow

The project uses Git and GitHub for version control, individual feature branches, incremental commits, team collaboration and pull requests.

Each team member develops their assigned functionality in a separate feature branch before integrating it into the main project.

### Individual Responsibilities

#### Abhinass Singh

- Role-based authorization
- Spring Security configuration
- RestTemplate configuration
- Main application microservice integration
- Inventory DTO classes
- Live Inventory controller
- Inventory statistics calculations
- Stock movement user interface
- Microservice error handling
- Navigation integration
- Integration documentation

#### Harpreet Kaur

- User registration
- Database authentication
- Inventory microservice development
- Inventory movement entity
- Inventory repository
- Inventory service
- REST API implementation
- H2 database configuration
- Sample inventory data
- Microservice testing

#### Inderjeet Singh Gharu

- Administrator dashboard
- Product administration
- User administration
- Account management
- Administrator statistics
- Admin inventory analytics integration
- Product catalog navigation and product details improvements
- Sample product initialization
- Final integration testing and documentation

## Academic Information

- Institution: Humber Polytechnic
- Program: Computer Programming
- Course: CPAN-228 – Web Application Development
- Team: CodeCrafters
- Project: StockFlow Inventory Management System
- Deliverables: 1, 2 and 3

---

Developed by Abhinass Singh, Harpreet Kaur and Inderjeet Singh Gharu.


# StockFlow Inventory Management System

StockFlow is a secure warehouse inventory management web application developed by CodeCrafters for CPAN-228 – Web Application Development at Humber Polytechnic.

The application allows users to manage inventory products, search and filter records, view inventory statistics, and access different features based on their assigned roles.

## Team Members

| Team Member | Deliverable 2 Contribution |
|---|---|
| Abhinass Singh | Role-Based Authorization and Security |
| Harpreet Kaur | User Registration and Authentication |
| Inderjeet Singh Gharu | Admin Dashboard and Management |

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
- Secure password encryption using BCrypt hashing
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

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- Thymeleaf
- H2 Database
- Bootstrap
- HTML5
- CSS3
- JavaScript
- Maven
- JUnit
- Git and GitHub

## Project Structure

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

## How to Run the Application

### Requirements

- Java JDK 21 or later
- Git
- VS Code or IntelliJ IDEA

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

### 3. Start the Application

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Open the Application

http://localhost:8080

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

Run the automated tests using:

```powershell
.\mvnw.cmd clean test
```

### Latest Test Results

| Result | Count |
|---|---|
| Total Tests | 40 |
| Passed | 40 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

Build Status: SUCCESS

## Security Features

- BCrypt password hashing
- Database-based user authentication
- Role-based access control
- Protected administrator routes
- CSRF protection
- Restricted product deletion
- Secure account management
- Password configuration through environment variables

## Development Workflow

The project uses Git and GitHub for version control, individual feature branches, incremental commits, team collaboration and pull requests.

## Academic Information

- Institution: Humber Polytechnic
- Program: Computer Programming
- Course: CPAN-228 – Web Application Development
- Team: CodeCrafters
- Project: StockFlow Inventory Management System
- Deliverable: 2

---

Developed by Abhinass Singh, Harpreet Kaur and Inderjeet Singh Gharu.

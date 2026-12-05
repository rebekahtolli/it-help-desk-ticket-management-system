
# IT Help Desk Ticket Management System

A web-based IT Help Desk Ticket Management System that allows users to submit IT support requests and allows IT staff to manage those requests.

## Project Description

The IT Help Desk Ticket Management System provides a centralized way for an organization to submit and manage IT support requests. Support Requesters can create tickets describing their issues, while IT staff can view, search, assign, update, resolve, and close tickets.

The system is designed for small to medium-sized organizations and replaces the need to manage support requests through email, phone calls, or in-person communication.

## Main Features

### Authentication and User Access

- Log in using a username and password
- Authenticate users through Spring Security
- Support role-based access for IT Staff and Support Requesters
- Display features based on the user's assigned role
- Log out and clear the active application session
- Protect backend API endpoints from unauthorized access

### Support Requester

- Create a new support ticket
- Enter a ticket title and description
- Select a category
- Select a priority
- Receive a unique ticket ID
- View submitted tickets
- Search and filter personal tickets
- View ticket status and assignment information
- View troubleshooting notes that are visible to requesters

### IT Staff

- View submitted tickets
- Search tickets by ID or keyword
- Filter tickets by status, priority, and category
- Assign tickets to IT staff
- Reassign tickets when needed
- Update ticket status
- Update ticket priority
- Update ticket category
- Add troubleshooting notes
- Control whether staff notes are visible to requesters
- Resolve tickets
- Close tickets

### Validation and Error Handling

The system includes validation and error handling for:

- Required ticket fields
- Invalid ticket priority or status values
- Missing ticket categories
- Tickets that cannot be found
- Invalid staff assignments
- Searches with no matching tickets
- Invalid login credentials
- Unauthorized access to protected endpoints
- Empty troubleshooting notes
- Troubleshooting notes exceeding 2,000 characters

The backend validates requests to help prevent invalid information from being saved.

## Project Tech Stack

### Frontend

- React
- Vite
- JavaScript
- HTML
- CSS

### Backend

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- REST API
- Maven

### Database

- MySQL

### Development Tools

- Visual Studio Code
- Git
- GitHub
- MySQL Workbench

## Testing / Software Versions

The application was developed and tested using the following software versions:

- Java: OpenJDK Temurin 25.0.4.1 LTS
- Node.js: 24.21.0
- npm: 11.19.0
- Maven: 3.9.16
- MySQL Server: 8.0.46
- MySQL Workbench: 8.0.46
- Vite: 8.3.0

## Project Structure

```text
it-help-desk-ticket-management-system/
│
├── backend/
│   ├── src/
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

## System Architecture

The system uses a three-tier architecture.

### Presentation Layer

The React frontend provides the Support Requester interface, login screen, and IT Staff Dashboard.

### Application Layer

The Spring Boot backend handles authentication, REST API requests, ticket management, validation, access control, and application logic.

### Data Layer

The MySQL database stores ticket and user information along with categories, ticket history, and ticket notes.

The frontend communicates with the backend through REST API requests.

## Authentication and Access Control

The application uses Spring Security with HTTP Basic authentication. User passwords are stored using BCrypt password hashing.

Users must log in before accessing protected application features. The backend determines the user's role and restricts access based on that role.

### Support Requester Permissions

- Submit new tickets
- View their own tickets
- View notes that are marked as visible to requesters
- Cannot access staff-only ticket management features

### IT Staff Permissions

- View and search the ticket queue
- Access and manage tickets
- Assign and reassign tickets
- Update ticket status, priority, and category
- Add troubleshooting notes

The backend enforces these restrictions so that hiding staff controls in the frontend is not the only form of access protection.

## Demo Test Accounts

The following accounts are available for testing the application.

| Name | Username | Password | Role |
|---|---|---|---|
| Rebekah Tolliver | rebekah.tolliver | StaffDemo123! | IT Staff |
| Griffin Hulet | griffin.hulet | StaffDemo123! | IT Staff |
| Alex Carter | alex.carter | RequesterDemo123! | Requester |
| Kaleb Edwards | kaleb.edwards | RequesterDemo123! | Requester |

The requester accounts can be used to test account-specific ticket visibility and access restrictions. The IT staff accounts can be used to test ticket management, assignments, and conversation features.

These accounts are for development and testing purposes only and should not be used in a production environment.

## Database Setup

The application uses MySQL for persistent data storage.

Create a database named:

```sql
CREATE DATABASE helpdesk_db;
```

The default database URL is:

```text
jdbc:mysql://localhost:3306/helpdesk_db
```

The application currently uses the following MySQL connection settings in `application.properties`:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/helpdesk_db}
spring.datasource.username=helpdesk
spring.datasource.password=Helpdesk123!
```

Make sure the MySQL user has permission to access the `helpdesk_db` database.

The `DB_URL` environment variable can be used to override the default database URL. Update the username and password in `application.properties` to match your local MySQL configuration. Do not commit actual database credentials to a public repository.

The application uses Hibernate to update the database schema when the backend starts.

## Running the Application

### Start the Backend

Open a terminal in the `backend` directory and run:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

### Start the Frontend

Open another terminal in the `frontend` directory.

If the dependencies have not already been installed, run:

```powershell
npm.cmd install
```

Then run:

```powershell
npm.cmd run dev
```

The frontend will normally be available at:

```text
http://localhost:5173
```

Open the provided address in a web browser.

## Using the System

### Logging In

1. Open the application.
2. Enter a valid username and password.
3. The system authenticates the user and displays the appropriate interface based on their role.

### Creating a Ticket

1. Log in using a Support Requester account.
2. Enter a ticket title.
3. Enter a description of the issue.
4. Select a category.
5. Select a priority.
6. Submit the ticket.
7. The system creates the ticket and provides a ticket ID.

### Managing a Ticket

IT staff can manage submitted tickets from the IT Staff Dashboard.

1. Log in using an IT Staff account.
2. Find the ticket using the search or filters.
3. Open the ticket.
4. Assign or reassign an IT staff member.
5. Update the status, priority, or category as needed.
6. Add troubleshooting notes when necessary.
7. Resolve the ticket when the issue has been addressed.
8. Close the ticket when the request is complete.

Changes are saved through the backend and stored in the MySQL database.

### Adding Troubleshooting Notes

IT staff can add notes to document troubleshooting steps and ticket updates. Staff can choose whether a note is visible to the Support Requester.

Support Requesters can view notes marked as visible to them, while internal notes remain restricted to IT Staff.

Notes are required to contain text and cannot exceed 2,000 characters.

## Ticket Statuses

- Open
- In Progress
- Resolved
- Closed

## Ticket Priorities

- Low
- Medium
- High

## Ticket Categories

- Hardware
- Software
- Network/Internet
- Account/Access
- Other

## Data Persistence

Ticket information is stored in the MySQL database.

Changes to ticket assignments, status, priority, category, and troubleshooting notes are saved through the backend. This allows ticket information to remain available after refreshing the application or restarting the backend.

User information and roles are also stored in the database.

## API Endpoints

The backend provides REST API endpoints for authentication, ticket operations, and troubleshooting notes. Protected endpoints require authentication.

### Authentication

```text
GET    /api/auth/me
```

### Ticket Operations

```text
GET    /api/tickets
GET    /api/tickets/{id}
GET    /api/tickets/staff
POST   /api/tickets
PUT    /api/tickets/{id}/assignment
PUT    /api/tickets/{id}/status
PUT    /api/tickets/{id}/priority
PUT    /api/tickets/{id}/category
```

### Ticket Notes

```text
GET    /api/tickets/{ticketId}/notes
POST   /api/tickets/{ticketId}/notes
```

The staff ticket endpoint and ticket management operations are restricted to IT Staff. Requesters are limited to their own ticket information and notes they are permitted to view.
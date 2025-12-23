# todolistai - Full-Stack Todo List Application

## Project Information

**Repository:** https://github.com/jan255/todolistai
**GitHub Project:** Prototyp projektu nr 1
**Type:** Spring Boot Full-Stack Application with RESTful API Backend and Vaadin Frontend (JDK 21 / Corretto)
**Status:** POC/Prototype (Project Prototype Nr 1)
**Created:** December 20, 2025

## Project Description

A full-stack todo list application built with Spring Boot, featuring a RESTful API backend and a Vaadin framework frontend. The application allows users to manage their to-do list with complete user authentication and authorization.

**This is a Proof of Concept (POC) project** designed for rapid development and testing with minimal dependencies. The focus is on demonstrating core functionality quickly without complex infrastructure setup. Data is stored in-memory for simplicity, making the application ready to run immediately without database configuration.

## Learning Goals

This project focuses on developing the following skills:
- **User Authentication** - Registration and login with token generation
- **Schema Design and Databases** - Proper data modeling for users and todos
- **RESTful API Design** - Standard REST endpoints and HTTP methods
- **CRUD Operations** - Complete Create, Read, Update, Delete functionality
- **Error Handling** - Proper validation and error responses
- **Security** - Password hashing, token authentication, authorization
- **Frontend Development** - Building modern web UIs with Vaadin framework
- **Full-Stack Integration** - Connecting frontend and backend components

## Technology Stack

### Backend
- **Framework:** Spring Boot 3.2.1
- **Language:** Java
- **JDK Version:** 21 (Amazon Corretto)
- **Database:** H2 In-Memory Database
- **Authentication:** Token-based (JWT)
- **Security:** Spring Security
- **Build Tool:** Maven
- **Dependencies:** Spring Web, Spring Data JPA, Spring Security, Vaadin, JWT (jjwt)
- **Approach:** Minimal dependencies for quick POC development

### Frontend
- **Framework:** Vaadin
- **Language:** Java
- **UI Components:** Vaadin Flow components

### Development Tools
- **IDE:** IntelliJ IDEA
- **Version Control:** Git/GitHub
- **Build Tool:** Maven or Gradle

## API Endpoints

### User Management

#### User Registration
**Endpoint:** `POST /register`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@doe.com",
  "password": "password"
}
```

**Behavior:**
- Validate the provided details
- Ensure email is unique
- Hash the password before storing
- Store user details in the database

**Success Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"
}
```

**Notes:** Token can be JWT or a random string for authentication

---

#### User Login
**Endpoint:** `POST /login`

**Request Body:**
```json
{
  "email": "john@doe.com",
  "password": "password"
}
```

**Behavior:**
- Validate email and password
- Authenticate the user

**Success Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"
}
```

---

### Todo Operations (Authenticated)

**Authentication:** All todo endpoints require a valid token in the `Authorization` header.

**Error Responses:**
- **401 Unauthorized** - Missing or invalid token
  ```json
  {
    "message": "Unauthorized"
  }
  ```
- **403 Forbidden** - User not authorized to access/modify the resource
  ```json
  {
    "message": "Forbidden"
  }
  ```

---

#### Create Todo Item
**Endpoint:** `POST /todos`

**Headers:**
- `Authorization: <token>`

**Request Body:**
```json
{
  "title": "Buy groceries",
  "description": "Buy milk, eggs, and bread"
}
```

**Success Response:**
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Buy milk, eggs, and bread"
}
```

---

#### Get Todo Items
**Endpoint:** `GET /todos?page=1&limit=10`

**Headers:**
- `Authorization: <token>`

**Query Parameters:**
- `page` - Page number for pagination
- `limit` - Number of items per page

**Success Response:**
```json
{
  "data": [
    {
      "id": 1,
      "title": "Buy groceries",
      "description": "Buy milk, eggs, bread"
    },
    {
      "id": 2,
      "title": "Pay bills",
      "description": "Pay electricity and water bills"
    }
  ],
  "page": 1,
  "limit": 10,
  "total": 2
}
```

---

#### Update Todo Item
**Endpoint:** `PUT /todos/{id}`

**Headers:**
- `Authorization: <token>`

**Request Body:**
```json
{
  "title": "Buy groceries",
  "description": "Buy milk, eggs, bread, and cheese"
}
```

**Behavior:**
- Validate user authentication
- Verify user is the creator of the todo item
- Return 403 Forbidden if user is not authorized

**Success Response:**
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Buy milk, eggs, bread, and cheese"
}
```

---

#### Delete Todo Item
**Endpoint:** `DELETE /todos/{id}`

**Headers:**
- `Authorization: <token>`

**Behavior:**
- Validate user authentication
- Verify user is the creator of the todo item
- Return 403 Forbidden if user is not authorized

**Success Response:** Status code `204 No Content`

---

## Frontend Architecture

### Vaadin Framework

The frontend is built using the Vaadin framework, a Java-based web framework for building modern web applications with a component-based architecture.

#### Key Features
- **Server-side rendering** - UI logic runs on the server in Java
- **Component-based UI** - Reusable UI components with type-safe Java API
- **Automatic client-server communication** - No need to write REST client code
- **Responsive design** - Mobile-friendly layouts and components

#### Main Views
- **Login View** - User authentication interface
- **Registration View** - New user registration form
- **Todo List View** - Main todo management interface with:
  - List of todos with pagination
  - Create new todo form
  - Edit/Delete actions for each todo
  - Filter and search capabilities

#### Integration with Backend
- The Vaadin frontend will communicate with the RESTful API backend
- Token-based authentication will be handled through HTTP headers
- Proper error handling and user feedback for all API interactions

## Key Requirements

### Authentication & Authorization
- Users must register with name, email, and password
- Passwords must be hashed before storage
- Token-based authentication (JWT or custom)
- Protected endpoints require valid token in Authorization header
- Users can only modify their own todo items

### Security Features
- Email uniqueness validation
- Password hashing
- Token validation on protected routes
- Proper HTTP status codes (401 Unauthorized, 403 Forbidden)
- Input data validation

### Data Management
- **In-Memory Storage** - Data persists only during application runtime (POC approach)
- HashMap-based data structures or H2 in-memory database
- Pagination support for todo lists
- Filtering capabilities
- Data validation on all inputs
- **Note:** Data will be lost on application restart (suitable for POC/testing)

## Development Guidelines

### Code Standards
- Use Java 21 features and best practices
- Follow RESTful API design principles
- Implement proper error handling with meaningful messages
- Write clean, maintainable, and well-documented code
- Include unit and integration tests

### Security Best Practices
- Never store passwords in plain text
- Validate all user inputs
- Use parameterized queries to prevent SQL injection
- Implement proper CORS configuration
- Use HTTPS in production

### Git Workflow
- Main branch: `main`
- Commit messages should be clear and descriptive
- Use meaningful branch names for features

### GitHub Project Management
- **Project Name:** Prototyp projektu nr 1
- **Project Type:** GitHub Project Board (Kanban)
- **Issue Management:** Every single issue MUST be linked to this GitHub project
- **Workflow:** All tasks, features, and bugs should be tracked through issues in this project

**Creating Issues:**
When creating new issues:
1. Create the issue with appropriate title and description
2. Link the issue to the "Prototyp projektu nr 1" GitHub project
3. Add relevant labels (feature, bug, enhancement, documentation, etc.)
4. **Set status to "Backlog" in the Kanban board** - All new issues MUST start in Backlog status
5. Issues will be moved through the Kanban workflow as work progresses

**Kanban Workflow:**
- **Backlog** - All new issues start here (required initial status)
- Issues move through columns as development progresses
- Only add issues with Backlog status initially

**Issue Dependencies & Blocking:**
Issues can have relationships with other issues:
- **Blocked by** - This issue is blocked by another issue and cannot be worked on
- **Blocking** - This issue is blocking another issue from being started

**Rules:**
- **CRITICAL:** You CANNOT work on an issue that is marked as "blocked by" another issue
- The blocking issue must be completed first before work can begin on the blocked issue
- Always check issue dependencies before starting work
- Update blocking relationships as issues are completed

**Issue Templates:**
All issues should include:
- Clear description of the task/feature/bug
- Acceptance criteria or expected behavior
- Reference to the GitHub project: "Prototyp projektu nr 1"
- Any relevant technical details or dependencies
- Any blocking or blocked-by relationships with other issues

## Getting Started

### Prerequisites
- JDK 21 (Amazon Corretto recommended)
- IntelliJ IDEA or compatible IDE
- Git
- Maven or Gradle (build tool)
- Node.js (required for Vaadin frontend build)

**No database installation required** - Application uses in-memory storage for quick POC setup.

### Setup
```bash
git clone https://github.com/jan255/todolistai.git
cd todolistai
# Build and run the application
# No database configuration needed - uses in-memory storage
```

### Quick Start Benefits
- **Zero database setup** - No database installation or configuration required
- **Instant run** - Clone, build, and run immediately
- **Minimal dependencies** - Focus on core functionality without infrastructure complexity
- **Perfect for POC** - Quick iterations and testing without persistence overhead

## Backlog Management

<!-- BACKLOG.MD MCP GUIDELINES START -->

<CRITICAL_INSTRUCTION>

## BACKLOG WORKFLOW INSTRUCTIONS

This project uses Backlog.md MCP for all task and project management activities.

**CRITICAL GUIDANCE**

- If your client supports MCP resources, read `backlog://workflow/overview` to understand when and how to use Backlog for this project.
- If your client only supports tools or the above request fails, call `backlog.get_workflow_overview()` tool to load the tool-oriented overview (it lists the matching guide tools).

- **First time working here?** Read the overview resource IMMEDIATELY to learn the workflow
- **Already familiar?** You should have the overview cached ("## Backlog.md Overview (MCP)")
- **When to read it**: BEFORE creating tasks, or when you're unsure whether to track work

These guides cover:
- Decision framework for when to create tasks
- Search-first workflow to avoid duplicates
- Links to detailed guides for task creation, execution, and completion
- MCP tools reference

You MUST read the overview resource to understand the complete workflow. The information is NOT summarized here.

</CRITICAL_INSTRUCTION>

<!-- BACKLOG.MD MCP GUIDELINES END -->

## Contributing

This is a prototype project. Contribution guidelines will be established as the project matures.

## License

License information to be determined.

## Contact

Repository Owner: jan255
GitHub: https://github.com/jan255

---

## POC Implementation Notes

**Current Approach:**
- In-memory data storage using HashMap or H2 in-memory mode
- No database configuration required
- Data resets on application restart
- Optimized for quick development and testing

**Future Enhancements (Post-POC):**
If this POC is successful, the following enhancements could be considered:
- Persistent database (PostgreSQL, MySQL, or file-based H2)
- Data persistence across application restarts
- Advanced caching strategies
- Production-ready configuration management

---

**Note:** This is an active POC/prototype project designed for rapid development with minimal dependencies. Documentation will be updated as features are implemented and the project evolves.

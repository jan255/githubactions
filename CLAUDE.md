# todolistai - Full-Stack Todo List Application

## Project Information

**Repository:** https://github.com/jan255/todolistai
**GitHub Project:** Prototyp projektu nr 1
**Type:** Spring Boot Full-Stack Application with RESTful API Backend and Vaadin Frontend (JDK 21 / Corretto)
**Status:** POC/Prototype (Project Prototype Nr 1) - **INITIAL SETUP PHASE**
**Created:** December 20, 2025
**Last Updated:** January 3, 2026

## Current Implementation Status

**⚠️ IMPORTANT: This project is in the initial setup phase. Only the project skeleton has been created.**

### ✅ Completed
- Spring Boot 3.2.1 project structure initialized
- Maven configuration with all required dependencies (Spring Web, Security, Data JPA, Vaadin, JWT, H2, Lombok)
- Application configuration (`application.properties`) with H2 database, JWT settings, and Vaadin setup
- Basic Vaadin frontend directory structure
- Git repository initialized with proper `.gitignore`
- Main application class (`TodolistaiApplication.java`)

### ❌ Not Yet Implemented
- **Domain Entities** - User and Todo entities
- **Repositories** - JPA repositories for data access
- **Services** - Business logic layer
- **Controllers** - REST API endpoints (register, login, todos CRUD)
- **Security Configuration** - JWT authentication, password encoding, security filters
- **DTOs** - Request/Response objects for API
- **Validators** - Input validation logic
- **Exception Handling** - Global exception handlers
- **Vaadin Views** - Login, Registration, Todo List UI components
- **Tests** - Unit and integration tests

### 📋 Next Steps for Implementation
1. Create domain model (User and Todo entities)
2. Set up Spring Security with JWT authentication
3. Implement REST API endpoints
4. Create Vaadin frontend views
5. Add comprehensive error handling
6. Write tests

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

## Codebase Structure

```
todolistai/
├── .claude/                    # Claude Code configuration
│   └── settings.local.json     # Local permissions settings
├── .git/                       # Git repository
├── .idea/                      # IntelliJ IDEA configuration
├── frontend/                   # Vaadin frontend resources
│   └── index.html              # Main HTML template
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── todolistai/
│   │   │           ├── TodolistaiApplication.java  # Main Spring Boot application
│   │   │           ├── config/                      # Configuration classes (to be created)
│   │   │           ├── controller/                  # REST API controllers (to be created)
│   │   │           ├── dto/                         # Data Transfer Objects (to be created)
│   │   │           ├── entity/                      # JPA entities (to be created)
│   │   │           ├── exception/                   # Custom exceptions (to be created)
│   │   │           ├── repository/                  # Spring Data JPA repositories (to be created)
│   │   │           ├── security/                    # Security components (to be created)
│   │   │           ├── service/                     # Business logic services (to be created)
│   │   │           └── view/                        # Vaadin views (to be created)
│   │   └── resources/
│   │       └── application.properties               # Application configuration
│   └── test/                                        # Test directory (to be populated)
├── .gitignore                  # Git ignore rules
├── CLAUDE.md                   # This file - AI assistant instructions
├── pom.xml                     # Maven configuration
└── readme.md                   # Project requirements
```

### Package Organization Conventions

When implementing features, follow this package structure:

#### `entity` package
- JPA entity classes annotated with `@Entity`
- Represents database tables
- Example: `User.java`, `Todo.java`
- Use Lombok annotations (`@Data`, `@Entity`, `@Table`, etc.)

#### `dto` package
- Request and Response objects for API endpoints
- Separate concerns: `request/` and `response/` subpackages recommended
- Example: `LoginRequest.java`, `RegisterRequest.java`, `TodoResponse.java`
- Use validation annotations (`@NotNull`, `@Email`, etc.)

#### `repository` package
- Spring Data JPA repository interfaces
- Extend `JpaRepository<Entity, ID>`
- Example: `UserRepository.java`, `TodoRepository.java`

#### `service` package
- Business logic layer
- Interface + Implementation pattern recommended
- Example: `UserService.java` (interface), `UserServiceImpl.java` (implementation)
- Annotate implementations with `@Service`

#### `controller` package
- REST API endpoints
- Annotate with `@RestController` and `@RequestMapping`
- Example: `AuthController.java`, `TodoController.java`
- Handle HTTP requests and return ResponseEntity

#### `security` package
- JWT utilities, authentication filters, security configuration
- Example: `JwtUtil.java`, `JwtAuthenticationFilter.java`, `SecurityConfig.java`

#### `config` package
- Spring configuration classes
- Example: `SecurityConfig.java`, `WebConfig.java`
- Annotate with `@Configuration`

#### `exception` package
- Custom exception classes
- Global exception handler with `@ControllerAdvice`
- Example: `ResourceNotFoundException.java`, `GlobalExceptionHandler.java`

#### `view` package
- Vaadin UI components and views
- Annotate with `@Route`
- Example: `LoginView.java`, `TodoListView.java`, `RegisterView.java`

## Development Guidelines

### Code Standards
- Use Java 21 features and best practices
- Follow RESTful API design principles
- Implement proper error handling with meaningful messages
- Write clean, maintainable, and well-documented code
- Include unit and integration tests
- Use Lombok to reduce boilerplate code
- Follow Spring Boot conventions and best practices

### Naming Conventions
- **Entities**: Singular nouns (e.g., `User`, `Todo`)
- **Repositories**: `<Entity>Repository` (e.g., `UserRepository`)
- **Services**: `<Entity>Service` / `<Entity>ServiceImpl` (e.g., `UserService`, `UserServiceImpl`)
- **Controllers**: `<Feature>Controller` (e.g., `AuthController`, `TodoController`)
- **DTOs**: Descriptive names with purpose (e.g., `LoginRequest`, `TodoResponse`)
- **Vaadin Views**: `<Feature>View` (e.g., `LoginView`, `TodoListView`)

### Security Best Practices
- Never store passwords in plain text - use BCryptPasswordEncoder
- Validate all user inputs using Bean Validation annotations
- Use parameterized queries (JPA handles this automatically)
- Implement proper CORS configuration
- Use HTTPS in production
- JWT secret key must be strong (minimum 256 bits) and stored securely
- Implement token expiration and validation

### Git Workflow
- Main branch: `main`
- Feature branches: `claude/claude-md-<session-id>` (for Claude Code sessions)
- Commit messages should be clear and descriptive
- Use meaningful commit messages that explain the "why"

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

### Build and Run Commands

```bash
# Build the project (clean install)
mvn clean install

# Run the application
mvn spring-boot:run

# Run tests
mvn test

# Build without tests
mvn clean install -DskipTests

# Access the application
# - Frontend: http://localhost:8080
# - H2 Console: http://localhost:8080/h2-console
#   (JDBC URL: jdbc:h2:mem:todolistdb, User: sa, Password: <empty>)
```

## AI Assistant Instructions

This section provides specific guidance for AI assistants (like Claude Code) working on this codebase.

### Understanding the Project

1. **Read First**: Before implementing any feature, review:
   - This CLAUDE.md file (current implementation status, conventions)
   - `readme.md` (project requirements and API specifications)
   - `pom.xml` (dependencies and build configuration)
   - `application.properties` (runtime configuration)

2. **Check Implementation Status**: Always verify what's already implemented by:
   - Reading the "Current Implementation Status" section above
   - Exploring the `src/main/java/com/todolistai/` directory
   - Running `find src -name "*.java"` to see existing files

### Development Workflow for AI Assistants

#### Phase 1: Planning
1. **Understand the requirement** - Read the user request carefully
2. **Check for existing code** - Verify what's already implemented
3. **Plan the implementation** - Identify which packages/classes need to be created or modified
4. **Consider dependencies** - Determine the order of implementation (e.g., entities before repositories)

#### Phase 2: Implementation
1. **Follow the layered architecture**:
   - Start with entities (domain model)
   - Then repositories (data access)
   - Then services (business logic)
   - Then controllers (API endpoints) or views (UI)
   - Finally, security configuration and exception handling

2. **Create files in the correct package**:
   - Use the package structure defined in "Package Organization Conventions"
   - Follow naming conventions strictly
   - Place files in `src/main/java/com/todolistai/<package>/`

3. **Use proper annotations**:
   - Entities: `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`, etc.
   - Repositories: `@Repository` (Spring Data JPA adds this automatically)
   - Services: `@Service`, `@Transactional`
   - Controllers: `@RestController`, `@RequestMapping`, `@GetMapping`, etc.
   - Configuration: `@Configuration`, `@Bean`
   - DTOs: Use validation annotations (`@NotNull`, `@Email`, `@Size`, etc.)

4. **Leverage Lombok**:
   - Use `@Data`, `@AllArgsConstructor`, `@NoArgsConstructor`, `@Builder` to reduce boilerplate
   - Use `@Slf4j` for logging

#### Phase 3: Testing and Verification
1. **After implementation**:
   - Run `mvn clean install` to verify the code compiles
   - Run `mvn test` if tests exist
   - Start the application with `mvn spring-boot:run` and verify it starts without errors
   - Test the endpoints if implementing REST API

2. **Common issues to check**:
   - Missing imports
   - Incorrect package names
   - Circular dependencies
   - Security configuration blocking endpoints
   - Missing `@Transactional` on service methods

### Implementation Priorities

When implementing features, follow this recommended order:

1. **Foundation** (Do this first):
   ```
   entity/User.java
   entity/Todo.java
   repository/UserRepository.java
   repository/TodoRepository.java
   ```

2. **Security Setup**:
   ```
   security/JwtUtil.java
   security/JwtAuthenticationFilter.java
   config/SecurityConfig.java
   ```

3. **DTOs**:
   ```
   dto/request/RegisterRequest.java
   dto/request/LoginRequest.java
   dto/request/TodoRequest.java
   dto/response/AuthResponse.java
   dto/response/TodoResponse.java
   dto/response/TodoListResponse.java
   ```

4. **Services**:
   ```
   service/UserService.java
   service/UserServiceImpl.java
   service/TodoService.java
   service/TodoServiceImpl.java
   ```

5. **Controllers**:
   ```
   controller/AuthController.java
   controller/TodoController.java
   ```

6. **Exception Handling**:
   ```
   exception/ResourceNotFoundException.java
   exception/UnauthorizedException.java
   exception/GlobalExceptionHandler.java
   ```

7. **Vaadin Views** (After REST API is working):
   ```
   view/LoginView.java
   view/RegisterView.java
   view/TodoListView.java
   ```

### Key Design Decisions

#### Authentication Flow
1. User registers via `/register` endpoint
2. Password is hashed using BCryptPasswordEncoder
3. JWT token is generated and returned
4. User logs in via `/login` endpoint
5. JWT token is validated on protected endpoints
6. Token is sent in `Authorization` header as `Bearer <token>`

#### Authorization
- Users can only access/modify their own todos
- Check user ownership in service layer before allowing operations
- Return 403 Forbidden if user attempts to access/modify another user's todo

#### Data Validation
- Use Bean Validation annotations on DTOs
- Validate in controller layer using `@Valid` annotation
- Return 400 Bad Request with validation errors

#### Error Responses
Follow this format for error responses:
```json
{
  "message": "Error description",
  "timestamp": "2026-01-03T10:30:00",
  "status": 400
}
```

### Common Patterns to Follow

#### Repository Pattern
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
```

#### Service Pattern
```java
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Implementation methods
}
```

#### Controller Pattern
```java
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        // Implementation
    }
}
```

### Testing Guidelines

When writing tests:
- Use `@SpringBootTest` for integration tests
- Use `@WebMvcTest` for controller tests
- Use `@DataJpaTest` for repository tests
- Mock dependencies using `@MockBean`
- Test both success and error scenarios
- Test authentication and authorization

### Troubleshooting Tips

**If the application won't start:**
- Check for syntax errors in Java files
- Verify all `@Autowired` or constructor-injected dependencies exist
- Check Spring Security configuration isn't blocking everything
- Review application.properties for typos

**If endpoints return 401/403:**
- Verify JWT token is being sent correctly
- Check SecurityConfig allows the endpoint
- Verify JwtAuthenticationFilter is processing the token
- Check user authentication in SecurityContext

**If database errors occur:**
- Verify entity annotations are correct
- Check repository methods are properly defined
- Ensure `@Transactional` is used on service methods
- Review H2 console to see actual database state

### Important Reminders for AI Assistants

1. **Always check current implementation status** before starting work
2. **Follow the package structure** exactly as defined
3. **Use Lombok** to reduce boilerplate code
4. **Test after implementation** by building and running the project
5. **Follow Spring Boot best practices** - don't reinvent the wheel
6. **Keep security in mind** - validate inputs, hash passwords, check authorization
7. **Update CLAUDE.md** if you make architectural decisions or add new patterns
8. **Reference the API specification** in readme.md when implementing endpoints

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

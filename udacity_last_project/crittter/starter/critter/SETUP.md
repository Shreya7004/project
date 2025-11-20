# Critter Chronologer - Setup Instructions

## Project Completion Status

This project has been fully implemented with the following components:

### Implemented Features

1. **Entity Classes**
   - Customer (user/Customer.java)
   - Employee (user/Employee.java)
   - Pet (pet/Pet.java)
   - Schedule (schedule/Schedule.java)

2. **Repository Interfaces**
   - CustomerRepository
   - EmployeeRepository
   - PetRepository
   - ScheduleRepository

3. **Service Classes**
   - CustomerService
   - EmployeeService
   - PetService
   - ScheduleService

4. **Controller Implementations**
   - UserController (handles Customer and Employee endpoints)
   - PetController
   - ScheduleController

## Database Configuration

### Option 1: MySQL (Default in main application.properties)

1. Install MySQL Server 8
2. Create a database named `critter`
3. Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/critter
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### Option 2: PostgreSQL (Currently configured)

1. Install PostgreSQL
2. Create a database named `critter`
3. The application.properties is already configured for PostgreSQL with default credentials

### Option 3: Docker (Recommended for quick setup)

Run MySQL in Docker:
```bash
docker run --name critter-mysql -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=critter -p 3306:3306 -d mysql:8
```

Or PostgreSQL in Docker:
```bash
docker run --name critter-postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=critter -p 5432:5432 -d postgres:latest
```

## Running the Application

1. Navigate to the project directory:
   ```bash
   cd crittter/starter/critter
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. Verify installation by visiting: http://localhost:8082/test

## Running Tests

The tests use an in-memory H2 database (configured in `src/test/resources/application.properties`).

Run all tests:
```bash
mvn test
```

Or run from IntelliJ IDEA:
- Navigate to `src/test/java/com/udacity/jdnd/course3/critter/CritterFunctionalTest.java`
- Right-click and select "Run CritterFunctionalTest"

## API Endpoints

### User Endpoints
- POST `/user/customer` - Create a customer
- GET `/user/customer` - Get all customers
- GET `/user/customer/pet/{petId}` - Get owner by pet ID
- POST `/user/employee` - Create an employee
- POST `/user/employee/{employeeId}` - Get employee by ID
- PUT `/user/employee/{employeeId}` - Set employee availability
- GET `/user/employee/availability` - Find employees for service

### Pet Endpoints
- POST `/pet` - Create a pet
- GET `/pet/{petId}` - Get pet by ID
- GET `/pet` - Get all pets
- GET `/pet/owner/{ownerId}` - Get pets by owner ID

### Schedule Endpoints
- POST `/schedule` - Create a schedule
- GET `/schedule` - Get all schedules
- GET `/schedule/pet/{petId}` - Get schedules for a pet
- GET `/schedule/employee/{employeeId}` - Get schedules for an employee
- GET `/schedule/customer/{customerId}` - Get schedules for a customer

## Testing with Postman

Import the Postman collection from `src/main/resources/Udacity.postman_collection.json` to test all endpoints.

## Notes

- The application uses JPA/Hibernate for ORM
- Database schema is auto-created on startup (ddl-auto=update)
- All tests should pass once the database is properly configured

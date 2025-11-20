# Critter Chronologer - Command Reference

## Prerequisites
- Java JDK 25 installed at: `C:\Program Files\Java\jdk-25`
- Maven wrapper included in project (mvnw.cmd)

## Navigation
```powershell
# Navigate to project directory
cd crittter/starter/critter
```

## Set Java Home (Required for each new terminal session)
```powershell
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
```

## Running the Application

### Start the Application
```powershell
.\mvnw.cmd spring-boot:run
```
- Application runs on: `http://localhost:8082`
- Press `Ctrl+C` to stop

### Run in Background
```powershell
Start-Process powershell -ArgumentList "-NoExit", "-Command", "`$env:JAVA_HOME='C:\Program Files\Java\jdk-25'; .\mvnw.cmd spring-boot:run"
```

## Testing

### Run All Tests
```powershell
.\mvnw.cmd test
```

### Run Tests with Detailed Output
```powershell
.\mvnw.cmd test -X
```

### Run Specific Test Class
```powershell
.\mvnw.cmd test -Dtest=CritterFunctionalTest
```

## Building

### Clean Build
```powershell
.\mvnw.cmd clean
```

### Compile Source Code
```powershell
.\mvnw.cmd compile
```

### Package Application (Creates JAR)
```powershell
.\mvnw.cmd package
```

### Clean and Build
```powershell
.\mvnw.cmd clean install
```

### Skip Tests During Build
```powershell
.\mvnw.cmd package -DskipTests
```

## Running Packaged Application

### Run JAR File
```powershell
java -jar target\critter-0.0.1-SNAPSHOT.jar
```

## Verification Commands

### Check Java Version
```powershell
java -version
```

### Check Maven Version
```powershell
.\mvnw.cmd -version
```

### Verify Java Home
```powershell
echo $env:JAVA_HOME
```

## Database

### Application Database
- **Development:** H2 in-memory database (MySQL dialect)
- **Test:** H2 in-memory database
- **Port:** 8082
- **Auto-creates tables on startup**

### H2 Console (if enabled)
```
http://localhost:8082/h2-console
```

## API Testing

### Using Postman
1. Import collection: `src/main/resources/Udacity.postman_collection.json`
2. Start application
3. Run requests against `http://localhost:8082`

### Using cURL Examples

**Create Customer:**
```powershell
curl -X POST http://localhost:8082/user/customer -H "Content-Type: application/json" -d '{\"name\":\"John Doe\",\"phoneNumber\":\"123-456-7890\"}'
```

**Get All Customers:**
```powershell
curl http://localhost:8082/user/customer
```

**Create Pet:**
```powershell
curl -X POST http://localhost:8082/pet -H "Content-Type: application/json" -d '{\"name\":\"Fluffy\",\"type\":\"CAT\",\"ownerId\":1}'
```

## Troubleshooting

### If JAVA_HOME Error Occurs
```powershell
# Set permanently (requires admin)
[System.Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-25", "Machine")

# Or set for current session
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
```

### If Port 8082 is Already in Use
```powershell
# Find process using port 8082
netstat -ano | findstr :8082

# Kill process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

### Clear Maven Cache
```powershell
Remove-Item -Recurse -Force ~\.m2\repository
```

### View Application Logs
Logs are displayed in the console where the application is running.

## Quick Start Workflow

```powershell
# 1. Navigate to project
cd crittter/starter/critter

# 2. Set Java Home
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"

# 3. Run tests to verify everything works
.\mvnw.cmd test

# 4. Start the application
.\mvnw.cmd spring-boot:run

# 5. Access API at http://localhost:8082
```

## Development Workflow

```powershell
# Make code changes, then:

# 1. Run tests
.\mvnw.cmd test

# 2. If tests pass, restart application
# Press Ctrl+C to stop current instance
.\mvnw.cmd spring-boot:run
```

## Production Build

```powershell
# 1. Clean previous builds
.\mvnw.cmd clean

# 2. Run tests
.\mvnw.cmd test

# 3. Package application
.\mvnw.cmd package

# 4. Run packaged JAR
java -jar target\critter-0.0.1-SNAPSHOT.jar
```

## Notes
- The application uses port **8082** (not the default 8080)
- Database is in-memory and resets on each restart
- All dependencies are downloaded automatically on first run
- Maven wrapper (mvnw.cmd) doesn't require Maven installation

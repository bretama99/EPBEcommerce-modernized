# EPBEcommerce

A Java-based e-commerce and inventory management backend built with
Spring Boot and PostgreSQL.

## Features

- User registration and JWT authentication
- Role-based access control
- Company and customer management
- Product and category management
- Inventory and stock transactions
- Order and preorder management
- Automatic preorder fulfillment
- Payment verification
- Document and image uploads
- Configurable email notifications
- WebSocket notifications
- Excel-based data imports

## Technology Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Spring Boot | 3.5.16 |
| Spring Security | 6 |
| Hibernate | 6.6 |
| PostgreSQL | 18.6 (locally verified) |
| Maven | 3.9.11 on Windows; 3.8.7 on Linux |
| JJWT | 0.12.6 |
| Apache POI | 6.0.0 |

## Prerequisites

- JDK 21
- Apache Maven
- PostgreSQL
- Git (optional)

Docker is not required.

## Database Setup

Start PostgreSQL on port 5432 and create an empty database:

```sql
CREATE DATABASE epharmacy;
```

Hibernate initializes the database schema when the application starts.
Use only synthetic data in development and testing.

## Environment Variables

| Variable | Default | Required |
|----------|---------|----------|
| DB_PORT | 5432 | No |
| DB_USERNAME | postgres | No |
| DB_PASSWORD | None | Yes |
| JWT_SECRET | None | Yes |
| SERVER_PORT | 8081 | No |
| SERVER_ADDRESS | Not explicitly configured | Recommended |
| FILE_UPLOAD_DIR | ./uploads | No |
| SCHEDULER_ENABLED | true | No |
| SPRING_SQL_INIT_MODE | never | No |
| MAIL_USERNAME | disabled@example.invalid | No |
| MAIL_PASSWORD | Empty | No |
| MAIL_HOST | localhost | No |
| MAIL_PORT | 587 | No |
| MAIL_ENABLED | false | No |
| APP_HOST | http://localhost:8080 | No |

The JWT secret must contain at least 64 random bytes encoded in Base64.
Never commit passwords, tokens or secret keys.

## Running on Linux

Configure the environment:

```bash
export DB_PORT=5432
export DB_USERNAME=postgres

read -rsp "PostgreSQL password: " DB_PASSWORD
echo
export DB_PASSWORD

export JWT_SECRET="$(openssl rand -base64 64 | tr -d '\n')"
export SCHEDULER_ENABLED=false
export SPRING_SQL_INIT_MODE=never
export FILE_UPLOAD_DIR=./uploads
export MAIL_ENABLED=false
export SERVER_PORT=8081
export SERVER_ADDRESS=127.0.0.1
export APP_HOST=http://127.0.0.1:8081
```

Build and start:

```bash
mvn clean package
java -jar target/ePharmacy_service.jar
```

## Running on Windows

Configure the environment using PowerShell:

```powershell
$env:DB_PORT = "5432"
$env:DB_USERNAME = "postgres"

$securePassword = Read-Host "PostgreSQL password" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $securePassword).Password

$bytes = New-Object byte[] 64
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$rng.Dispose()

$env:JWT_SECRET = [Convert]::ToBase64String($bytes)

$env:SCHEDULER_ENABLED = "false"
$env:SPRING_SQL_INIT_MODE = "never"
$env:FILE_UPLOAD_DIR = "./uploads"
$env:MAIL_ENABLED = "false"
$env:SERVER_PORT = "8081"
$env:SERVER_ADDRESS = "127.0.0.1"
$env:APP_HOST = "http://127.0.0.1:8081"
```

Build and start:

```powershell
mvn clean package
java -jar target/ePharmacy_service.jar
```

Configure environment variables in the same terminal used to start
the application.

Generating a new JWT secret invalidates previously issued tokens.

## Database Initialization

After the application initializes the database schema, execute the
role seed script from a separate terminal:

```bash
psql -h localhost -p 5432 -U postgres -d epharmacy \
  -v ON_ERROR_STOP=1 -f src/main/resources/data.sql
```

On Windows, use the installed PostgreSQL psql.exe executable.

The seed script initializes six roles and can be executed repeatedly
without inserting duplicate roles.

Automatic SQL initialization is disabled by default.

## Application Access

The local application is available at:

http://127.0.0.1:8081

Verify that unauthenticated access to a protected endpoint is rejected:

```bash
curl -i http://127.0.0.1:8081/accounts/users
```

Expected HTTP status: 401.

On Windows, use curl.exe instead of curl.

## File Storage

Uploaded files are stored under the configurable upload directory:

```text
uploads/
  inventory-item-images/
  profiles/
  uploadedOrderDocuments/
```

Uploaded files are excluded from version control.

Use only synthetic documents, images and fictional user information
during development and testing.

## Email Configuration

Email delivery is disabled by default.

SMTP hostname, port, username and password are configurable through
environment variables.

Do not enable email delivery during local testing unless an isolated
test mail server is available.

## Project Structure

```text
EPBEcommerce/
  src/
    main/
      java/
      resources/
  pom.xml
  README.md
  LICENSE
  .gitignore
```

## Building

```bash
mvn clean package
```

After all required Maven dependencies have been cached:

```bash
mvn -o clean package
```

## Testing

```bash
mvn test
```

The project contains automated unit tests covering inventory
preorder fulfillment and disabled email delivery. Representative manual smoke tests have also been performed.

## Verified Functionality

- Java 21 compilation
- Windows and Linux Maven builds
- Offline builds using populated local Maven caches
- Windows application startup
- PostgreSQL 18.6 connectivity
- Database schema initialization
- Idempotent role seed initialization
- JWT authentication
- Role-based authorization for tested endpoints
- Category creation, retrieval, search, update and soft deletion
- Inventory creation, retrieval, search and update
- Stock-in and stock-out transactions
- Transaction history
- Category and inventory Excel imports
- Order creation and stock allocation
- Preorder allocation and automatic fulfillment
- Inventory image upload and storage

## Known Limitations

- Some invalid requests return inappropriate HTTP status codes.
- Category and inventory input validation requires improvement.
- Stock transaction validation requires improvement.
- Inventory and customer reporting endpoints require investigation.
- PostgreSQL 16 compatibility has not been verified.
- Linux application runtime connectivity has not been verified.
- Offline builds depend on the availability of required dependencies.
- Payment processing, concurrent transactions and complete workflow
  coverage have not been verified.

This application should not be considered production-ready without
additional validation, security review and testing.

## License

See the LICENSE file for licensing information.
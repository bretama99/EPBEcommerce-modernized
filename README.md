# EPBEcommerce



EPBEcommerce is a Java-based e-commerce and inventory management

backend application built with Spring Boot and PostgreSQL.



## Features



- User registration and authentication

- JWT-based authentication

- Role-based access control

- Company and customer management

- Product and category management

- Inventory and stock management

- Order and pre-order management

- Payment verification

- Document and image uploads

- Email notifications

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

| Maven | 3.9.11 (locally verified) |

| JJWT | 0.12.6 |

| Apache POI | 6.0.0 |



## Prerequisites



- JDK 21

- Apache Maven

- PostgreSQL

- Git (optional)



Docker is not required for local development.



## Database Setup



Start PostgreSQL and create a database:



```sql

CREATE DATABASE epharmacy;

```



Hibernate creates or updates the database schema when the

application starts.



Use an empty development database containing only synthetic data.



## Environment Variables



| Variable | Default | Required |

|----------|---------|----------|

| DB\_PORT | 5432 | No |

| DB\_USERNAME | postgres | No |

| DB\_PASSWORD | None | Yes |

| JWT\_SECRET | None | Yes |

| SERVER\_ADDRESS | Set to 127.0.0.1 for local testing | Recommended |

| FILE\_UPLOAD\_DIR | ./uploads | No |

| SCHEDULER\_ENABLED | true | No |

| SPRING\_SQL\_INIT\_MODE | never | No |

| MAIL\_USERNAME | disabled@example.invalid | No |

| MAIL\_PASSWORD | Empty | No |

| MAIL\_HOST | localhost | No |

| APP\_HOST | http://localhost:8080 | No |



The JWT secret must be a Base64-encoded key containing at

least 64 random bytes for HS512 signing.



Never commit actual passwords, tokens or secret keys.



## Running on Linux



Configure the environment:



```bash

export DB\_PORT=5432

export DB\_USERNAME=postgres



read -rsp "PostgreSQL password: " DB\_PASSWORD

echo

export DB\_PASSWORD



export JWT\_SECRET="$(openssl rand -base64 64 | tr -d '\\n')"

export SCHEDULER\_ENABLED=false

export SPRING\_SQL\_INIT\_MODE=never

export FILE\_UPLOAD\_DIR=./uploads

export APP\_HOST=http://127.0.0.1:8081

export SERVER\_ADDRESS=127.0.0.1

```



Build and start:



```bash

mvn clean compile

mvn spring-boot:run -Dspring-boot.run.arguments=--server.address=127.0.0.1

```



## Running on Windows



Configure the environment using PowerShell:



```powershell

$env:DB\_PORT = "5432"

$env:DB\_USERNAME = "postgres"



$securePassword = Read-Host "PostgreSQL password" -AsSecureString

$env:DB\_PASSWORD = \[System.Net.NetworkCredential]::new("", $securePassword).Password



$bytes = New-Object byte\[] 64

$rng = \[System.Security.Cryptography.RandomNumberGenerator]::Create()

$rng.GetBytes($bytes)

$rng.Dispose()



$env:JWT\_SECRET = \[Convert]::ToBase64String($bytes)



$env:SCHEDULER\_ENABLED = "false"

$env:SPRING\_SQL\_INIT\_MODE = "never"

$env:FILE\_UPLOAD\_DIR = "./uploads"

$env:APP\_HOST = "http://127.0.0.1:8081"

$env:SERVER\_ADDRESS = "127.0.0.1"

```



Build and start:



```powershell

mvn clean compile

mvn spring-boot:run "-Dspring-boot.run.arguments=--server.address=127.0.0.1"

```



Environment variables must be configured in the same terminal

session used to start the application.



Generating a new JWT secret invalidates previously issued tokens.



## Application Access



The local application is available at:



http://127.0.0.1:8081



Verify that an unauthenticated request to a protected endpoint

is rejected:



```bash

curl -i http://127.0.0.1:8081/accounts/users

```



Expected response:



```text

HTTP/1.1 401

```



On Windows, use curl.exe instead of curl.



## File Storage



Uploaded files are stored under the configurable upload directory:



```text

uploads/

&#x20; inventory-item-images/

&#x20; profiles/

&#x20; uploadedOrderDocuments/

```



Uploaded files are excluded from version control.



Only synthetic files and fictional user information should be

used during development and testing.



## Database Initialization



The src/main/resources/data.sql file contains initial role data.



Automatic SQL initialization is disabled by default. Seed data

execution and repeatability require further verification.



## Project Structure



```text

EPBEcommerce/

&#x20; src/

&#x20;   main/

&#x20;     java/

&#x20;     resources/

&#x20; pom.xml

&#x20; README.md

&#x20; LICENSE

&#x20; .gitignore

```



## Building



```bash

mvn clean package

```



## Testing



```bash

mvn test

```



The project currently has no automated test suite.



Verified locally:



- Java 21 compilation

- Spring Boot application startup

- PostgreSQL 18.6 connectivity

- JPA repository initialization

- Localhost-only HTTP binding

- Unauthorized request rejection



Further verification is required for:



- PostgreSQL 16 compatibility

- JWT login and authenticated requests

- File upload and retrieval

- Excel imports

- Database seed initialization

- Complete business workflows

- Linux runtime compatibility



Email delivery requires additional configuration and should not

be exercised against real recipients during local testing.



## License



This project is licensed under the MIT License.

See the LICENSE file for details.




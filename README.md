# Calculator Servlet MySQL

A simple Maven web application that uses Java Servlets, HTML/CSS, JDBC, and MySQL to calculate two numbers and store every calculation.

## Project Structure

```text
calculator-servlet-mysql/
|-- pom.xml
|-- src/main/java/com/example/calculator
|   |-- config/DatabaseConfig.java
|   |-- dao/CalculationDao.java
|   |-- model/CalculationRecord.java
|   |-- service/CalculatorService.java
|   `-- web/
|       |-- CalculateServlet.java
|       |-- HistoryServlet.java
|       `-- HtmlRenderer.java
|-- src/main/resources/db/schema.sql
`-- src/main/webapp
    |-- index.html
    |-- assets/styles.css
    `-- WEB-INF/web.xml
```

## Requirements

- Java 17+
- Maven 3.9+
- MySQL 8+
- Apache Tomcat 10+ because the app uses `jakarta.servlet`

## Database Setup

Run the schema:

```bash
mysql -u root -p < src/main/resources/db/schema.sql
```

By default, the app connects to:

```text
jdbc:mysql://localhost:3306/calculator_db
user: root
password: empty
```

You can override these values with environment variables:

```bash
DB_URL=jdbc:mysql://localhost:3306/calculator_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
DB_USER=root
DB_PASSWORD=your_password
```

On Windows PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/calculator_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
$env:DB_USER="root"
$env:DB_PASSWORD="your_password"
```

## Build

```bash
mvn clean package
```

The WAR file will be created at:

```text
target/calculator.war
```

Deploy `target/calculator.war` to Tomcat 10+ and open:

```text
http://localhost:8080/calculator/
```

## Run With Docker

Build the WAR first:

```bash
mvn clean package
```

Create a local `.env` file from the example and set your own password:

```bash
cp .env.example .env
```

Example `.env` values:

```env
MYSQL_ROOT_PASSWORD=your_private_password
DB_USER=root
DB_PASSWORD=your_private_password
```

Do not commit `.env`. It is ignored by Git.

Then start MySQL and Tomcat:

```bash
docker compose up --build
```

Open:

```text
http://localhost:8080/calculator/
```

## Features

- Addition, subtraction, multiplication, and division
- Division-by-zero validation
- Calculation result page
- Recent calculation history page
- MySQL persistence through JDBC

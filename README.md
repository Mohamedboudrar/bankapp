# BanqueApp - Gestion Comptes Bancaires

A Java web application for managing bank accounts, clients, and operations using Struts 1.3 framework and MySQL database.

## 🚀 Quick Start

### Prerequisites

- **Java 11** or higher
- **Apache Maven** 3.6+
- **Apache Tomcat** 8.5+ or 9.x
- **MySQL** 8.0+

### Installation Steps

#### 1. Database Setup

```bash
# Start MySQL service
# On macOS with Homebrew:
brew services start mysql
# On Linux:
sudo systemctl start mysql

# Create the database and tables
mysql -u root -p < schema.sql
```

**Note:** The default database configuration in `DBConnection.java` uses:
- **Host:** `127.0.0.1:8889`
- **Database:** `banque_db`
- **Username:** `root`
- **Password:** `root`

If your MySQL configuration differs, update these values in:
```java
src/main/java/com/banque/dao/DBConnection.java
```

#### 2. Build the Application

```bash
# Navigate to project directory
cd BanqueApp

# Clean and build with Maven
mvn clean package
```

This will create a WAR file: `target/BanqueApp.war`

#### 3. Deploy to Tomcat

```bash
# Copy the WAR file to Tomcat webapps directory
cp target/BanqueApp.war $CATALINA_HOME/webapps/

# Start Tomcat
$CATALINA_HOME/bin/startup.sh  # macOS/Linux
# or
%CATALINA_HOME%\bin\startup.bat  # Windows
```

#### 4. Access the Application

Open your browser and navigate to:
```
http://localhost:8080/BanqueApp/
```

## 📁 Project Structure

```
BanqueApp/
├── src/
│   └── main/
│       ├── java/com/banque/
│       │   ├── actions/       # Struts action classes
│       │   ├── dao/           # Data Access Objects
│       │   └── forms/         # Form validation classes
│       ├── resources/
│       │   └── com/banque/resources/
│       │       └── ApplicationResources.properties
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── struts-config.xml
│           │   └── web.xml
│           ├── assets/
│           │   └── app.css
│           ├── index.jsp
│           └── jsp/           # JSP pages
├── schema.sql                 # Database schema and sample data
└── pom.xml                    # Maven configuration
```

## 🛠️ Technology Stack

- **Framework:** Apache Struts 1.3.10
- **Language:** Java 11
- **Build Tool:** Apache Maven
- **Database:** MySQL 8.0
- **Server:** Apache Tomcat
- **View Technology:** JSP + JSTL

## 📊 Database Schema

The application uses three main tables:

- **Client:** Stores customer information (code, name, address)
- **Compte:** Bank accounts linked to clients
- **Operation:** Transaction records (deposits/withdrawals)

Sample data is included in `schema.sql` for testing purposes.

## 🔧 Configuration

### Database Connection

Edit `src/main/java/com/banque/dao/DBConnection.java` to modify database settings:

```java
private static final String URL      = "jdbc:mysql://127.0.0.1:8889/banque_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER     = "root";
private static final String PASSWORD = "root";
```

### Tomcat Port

If Tomcat runs on a different port, update the access URL accordingly.

## 📝 Features

- **Client Management:** Add, view, and list clients
- **Account Management:** Create and consult bank accounts
- **Operations:** Perform deposits and withdrawals
- **Statistics:** View account statistics and transaction reports
- **Transaction History:** Filter operations by account and date period

## 🐛 Troubleshooting

### Database Connection Issues

- Ensure MySQL is running on the specified port (default: 8889)
- Verify database credentials in `DBConnection.java`
- Check that the `banque_db` database exists

### Build Errors

- Ensure Java 11 is installed: `java -version`
- Verify Maven installation: `mvn -version`
- Clean Maven cache: `mvn clean`

### Deployment Issues

- Verify Tomcat is running
- Check Tomcat logs in `$CATALINA_HOME/logs/catalina.out`
- Ensure the WAR file is correctly deployed

## 📄 License

This project is for educational purposes.

## 👥 Authors

- BanqueApp Development Team

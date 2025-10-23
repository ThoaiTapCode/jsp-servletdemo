# JSP-Servlet Multi-Language Product Management System

## Overview
This is a multilingual product management system built with JSP, Servlet, MySQL, and Bootstrap 5. The system supports multiple languages including Vietnamese, English, French, German, Japanese, and Spanish.

## Features
- ✅ Multi-language support (6 languages)
- ✅ Product CRUD operations
- ✅ Advanced search functionality
- ✅ Category management
- ✅ Responsive design
- ✅ Database integration with MySQL

## Prerequisites
- Java 8 or higher
- Apache Tomcat 9.0 or higher
- MySQL 8.0 or higher
- Maven (optional, for building)

## Setup Instructions

### 1. Database Setup
1. Start MySQL server
2. Run the SQL script to create the database and tables:
   ```sql
   mysql -u root -p < database_setup.sql
   ```
   Or copy and paste the contents of `database_setup.sql` into your MySQL client.

### 2. Database Configuration
Update the database connection settings in `src/main/java/com/multilang/util/DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/multilang_product_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "admin"; // Change to your MySQL password
```

### 3. Deploy to Tomcat
1. Copy the `JSP-Servlet` folder to your Tomcat's `webapps` directory
2. Rename it to `multilang-products` (or any name you prefer)
3. Start Tomcat server

### 4. Access the Application
- Open your browser and go to: `http://localhost:8080/multilang-products`
- The application should load with the home page

## Project Structure
```
JSP-Servlet/
├── src/main/java/com/multilang/
│   ├── dao/ProductDAO.java          # Data access layer
│   ├── filter/                      # Character encoding and language filters
│   ├── model/                       # Entity classes
│   ├── servlet/ProductServlet.java  # Main servlet controller
│   └── util/DatabaseConnection.java # Database connection utility
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── jsp/                     # JSP pages
│   │   ├── lib/                     # JAR dependencies
│   │   └── web.xml                  # Web application configuration
│   ├── css/style.css                # Custom styles
│   ├── js/main.js                   # JavaScript functions
│   └── index.jsp                     # Home page
└── database_setup.sql               # Database schema and sample data
```

## Features Added/Enhanced

### 1. Spanish Language Support
- Added `messages_es.properties` for Spanish translations
- Updated database with Spanish translations for all sample data

### 2. Advanced Search Functionality
- **Text Search**: Search by product name or description
- **Category Filter**: Filter products by category
- **Price Range**: Filter by price range
- **Combined Search**: Use multiple filters together

### 3. Enhanced User Interface
- Modern Bootstrap 5 design
- Responsive layout for mobile and desktop
- Interactive search form
- Language switcher
- Statistics dashboard

## API Endpoints
- `GET /products` - List all products
- `GET /products?action=detail&id={id}` - Product details
- `GET /products?action=add` - Add product form
- `GET /products?action=edit&id={id}` - Edit product form
- `GET /products?action=search` - Search products
- `POST /products?action=create` - Create product
- `POST /products?action=update` - Update product
- `POST /products?action=delete` - Delete product

## Troubleshooting

### Common Issues
1. **Database Connection Error**
   - Check MySQL server is running
   - Verify database credentials in `DatabaseConnection.java`
   - Ensure database `multilang_product_db` exists

2. **JSP Compilation Error**
   - Check Tomcat version compatibility
   - Verify JSTL library is in WEB-INF/lib
   - Check Java version compatibility

3. **Character Encoding Issues**
   - Ensure UTF-8 encoding is set in all files
   - Check database charset is utf8mb4

### Logs
- Check Tomcat logs in `logs/catalina.out`
- Check application logs for specific errors

## Development Notes
- The application uses prepared statements to prevent SQL injection
- All text is externalized to properties files for easy translation
- The system supports UTF-8 encoding for international characters
- Database schema is normalized for efficient multilingual data storage

## License
This is a demo project for educational purposes.

import java.sql.*;

public class CreateDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&authenticationPlugins=mysql_native_password";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.println("Connecting to MySQL...");
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            Statement stmt = conn.createStatement();
            
            System.out.println("Creating database...");
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS multilang_product_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            System.out.println("Database multilang_product_db created successfully!");
            
            // Switch to the created database
            stmt.executeUpdate("USE multilang_product_db");
            
            // Create Language table
            System.out.println("Creating Language table...");
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Language (
                    LanguageID CHAR(2) PRIMARY KEY,
                    Language VARCHAR(20) NOT NULL
                )
            """);
            
            // Create ProductCategory table
            System.out.println("Creating ProductCategory table...");
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS ProductCategory (
                    ProductCategoryID INT PRIMARY KEY AUTO_INCREMENT,
                    CanBeShipped BIT(1) NOT NULL DEFAULT 1
                )
            """);
            
            // Create Product table
            System.out.println("Creating Product table...");
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Product (
                    ProductID INT PRIMARY KEY AUTO_INCREMENT,
                    Price DECIMAL(10,2) NOT NULL,
                    Weight DECIMAL(4,2),
                    ProductCategoryID INT NOT NULL,
                    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID)
                )
            """);
            
            // Create ProductCategoryTranslation table
            System.out.println("Creating ProductCategoryTranslation table...");
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS ProductCategoryTranslation (
                    ProductCategoryID INT NOT NULL,
                    LanguageID CHAR(2) NOT NULL,
                    CategoryName VARCHAR(100) NOT NULL,
                    PRIMARY KEY (ProductCategoryID, LanguageID),
                    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID),
                    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
                )
            """);
            
            // Create ProductTranslation table
            System.out.println("Creating ProductTranslation table...");
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS ProductTranslation (
                    ProductID INT NOT NULL,
                    LanguageID CHAR(2) NOT NULL,
                    ProductName VARCHAR(100) NOT NULL,
                    ProductDescription VARCHAR(100),
                    PRIMARY KEY (ProductID, LanguageID),
                    FOREIGN KEY (ProductID) REFERENCES Product(ProductID),
                    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
                )
            """);
            
            System.out.println("All tables created successfully!");
            
            // Insert sample data
            System.out.println("Inserting sample data...");
            insertSampleData(stmt);
            
            System.out.println("Database setup completed successfully!");
            
            conn.close();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void insertSampleData(Statement stmt) throws SQLException {
        // Insert languages
        stmt.executeUpdate("""
            INSERT IGNORE INTO Language (LanguageID, Language) VALUES
            ('vi', 'Tieng Viet'),
            ('en', 'English'),
            ('fr', 'Francais'),
            ('de', 'Deutsch'),
            ('ja', 'Japanese'),
            ('es', 'Espanol')
        """);
        
        // Insert categories
        stmt.executeUpdate("""
            INSERT IGNORE INTO ProductCategory (ProductCategoryID, CanBeShipped) VALUES
            (1, 1),
            (2, 1),
            (3, 0)
        """);
        
        // Insert category translations
        stmt.executeUpdate("""
            INSERT IGNORE INTO ProductCategoryTranslation (ProductCategoryID, LanguageID, CategoryName) VALUES
            (1, 'vi', 'Dien tu'),
            (1, 'en', 'Electronics'),
            (1, 'fr', 'Electronique'),
            (1, 'de', 'Elektronik'),
            (1, 'ja', 'Electronics'),
            (1, 'es', 'Electronicos'),
            (2, 'vi', 'Quan ao'),
            (2, 'en', 'Clothing'),
            (2, 'fr', 'Vetements'),
            (2, 'de', 'Kleidung'),
            (2, 'ja', 'Clothing'),
            (2, 'es', 'Ropa'),
            (3, 'vi', 'Dich vu so'),
            (3, 'en', 'Digital Service'),
            (3, 'fr', 'Service numerique'),
            (3, 'de', 'Digitaler Service'),
            (3, 'ja', 'Digital Service'),
            (3, 'es', 'Servicio Digital')
        """);
        
        // Insert products
        stmt.executeUpdate("""
            INSERT IGNORE INTO Product (ProductID, Price, Weight, ProductCategoryID) VALUES
            (1, 599.99, 1.25, 1),
            (2, 29.99, 0.20, 2),
            (3, 99.99, NULL, 3)
        """);
        
        // Insert product translations
        stmt.executeUpdate("""
            INSERT IGNORE INTO ProductTranslation (ProductID, LanguageID, ProductName, ProductDescription) VALUES
            (1, 'vi', 'Smartphone ABC', 'Dien thoai thong minh cao cap'),
            (1, 'en', 'ABC Smartphone', 'Premium smartphone device'),
            (1, 'fr', 'Smartphone ABC', 'Appareil smartphone premium'),
            (1, 'de', 'ABC Smartphone', 'Premium-Smartphone-Gerat'),
            (1, 'ja', 'ABC Smartphone', 'Premium smartphone'),
            (1, 'es', 'Smartphone ABC', 'Dispositivo smartphone premium'),
            (2, 'vi', 'Ao thun cotton', 'Ao thun chat luong cao'),
            (2, 'en', 'Cotton T-shirt', 'High quality cotton t-shirt'),
            (2, 'fr', 'T-shirt en coton', 'T-shirt en coton de haute qualite'),
            (2, 'de', 'Baumwoll-T-Shirt', 'Hochwertiges Baumwoll-T-Shirt'),
            (2, 'ja', 'Cotton T-shirt', 'High quality cotton t-shirt'),
            (2, 'es', 'Camiseta de algodon', 'Camiseta de algodon de alta calidad'),
            (3, 'vi', 'Goi phan mem Pro', 'Goi phan mem chuyen nghiep'),
            (3, 'en', 'Pro Software Package', 'Professional software package'),
            (3, 'fr', 'Package logiciel Pro', 'Package logiciel professionnel'),
            (3, 'de', 'Pro Software-Paket', 'Professionelles Software-Paket'),
            (3, 'ja', 'Pro Software Package', 'Professional software'),
            (3, 'es', 'Paquete de Software Pro', 'Paquete de software profesional')
        """);
        
        System.out.println("Sample data inserted successfully!");
    }
}
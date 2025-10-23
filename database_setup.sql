-- Create database
CREATE DATABASE multilang_product_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE multilang_product_db;

-- Language table
CREATE TABLE Language (
    LanguageID CHAR(2) PRIMARY KEY,
    Language VARCHAR(20) NOT NULL
);

-- ProductCategory table
CREATE TABLE ProductCategory (
    ProductCategoryID INT PRIMARY KEY AUTO_INCREMENT,
    CanBeShipped BIT(1) NOT NULL DEFAULT 1
);

-- Product table
CREATE TABLE Product (
    ProductID INT PRIMARY KEY AUTO_INCREMENT,
    Price DECIMAL(10,2) NOT NULL,
    Weight DECIMAL(4,2),
    ProductCategoryID INT NOT NULL,
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID)
);

-- ProductCategoryTranslation table
CREATE TABLE ProductCategoryTranslation (
    ProductCategoryID INT NOT NULL,
    LanguageID CHAR(2) NOT NULL,
    CategoryName VARCHAR(100) NOT NULL,
    PRIMARY KEY (ProductCategoryID, LanguageID),
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID),
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
);

-- ProductTranslation table
CREATE TABLE ProductTranslation (
    ProductID INT NOT NULL,
    LanguageID CHAR(2) NOT NULL,
    ProductName VARCHAR(100) NOT NULL,
    ProductDescription VARCHAR(100),
    PRIMARY KEY (ProductID, LanguageID),
    FOREIGN KEY (ProductID) REFERENCES Product(ProductID),
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
);

-- Sample data
INSERT INTO Language (LanguageID, Language) VALUES
('vi', 'Tiếng Việt'),
('en', 'English'),
('fr', 'Français'),
('de', 'Deutsch'),
('ja', '日本語'),
('es', 'Español');

INSERT INTO ProductCategory (ProductCategoryID, CanBeShipped) VALUES
(1, 1),
(2, 1),
(3, 0);

INSERT INTO ProductCategoryTranslation (ProductCategoryID, LanguageID, CategoryName) VALUES
(1, 'vi', 'Điện tử'),
(1, 'en', 'Electronics'),
(1, 'fr', 'Électronique'),
(1, 'de', 'Elektronik'),
(1, 'ja', '電子機器'),
(1, 'es', 'Electrónicos'),
(2, 'vi', 'Quần áo'),
(2, 'en', 'Clothing'),
(2, 'fr', 'Vêtements'),
(2, 'de', 'Kleidung'),
(2, 'ja', '衣類'),
(2, 'es', 'Ropa'),
(3, 'vi', 'Dịch vụ số'),
(3, 'en', 'Digital Service'),
(3, 'fr', 'Service numérique'),
(3, 'de', 'Digitaler Service'),
(3, 'ja', 'デジタルサービス'),
(3, 'es', 'Servicio Digital');

INSERT INTO Product (ProductID, Price, Weight, ProductCategoryID) VALUES
(1, 599.99, 1.25, 1),
(2, 29.99, 0.20, 2),
(3, 99.99, NULL, 3);

INSERT INTO ProductTranslation (ProductID, LanguageID, ProductName, ProductDescription) VALUES
(1, 'vi', 'Smartphone ABC', 'Điện thoại thông minh cao cấp'),
(1, 'en', 'ABC Smartphone', 'Premium smartphone device'),
(1, 'fr', 'Smartphone ABC', 'Appareil smartphone premium'),
(1, 'de', 'ABC Smartphone', 'Premium-Smartphone-Gerät'),
(1, 'ja', 'ABCスマートフォン', 'プレミアムスマートフォン'),
(1, 'es', 'Smartphone ABC', 'Dispositivo smartphone premium'),
(2, 'vi', 'Áo thun cotton', 'Áo thun chất lượng cao'),
(2, 'en', 'Cotton T-shirt', 'High quality cotton t-shirt'),
(2, 'fr', 'T-shirt en coton', 'T-shirt en coton de haute qualité'),
(2, 'de', 'Baumwoll-T-Shirt', 'Hochwertiges Baumwoll-T-Shirt'),
(2, 'ja', 'コットンTシャツ', '高品質コットンTシャツ'),
(2, 'es', 'Camiseta de algodón', 'Camiseta de algodón de alta calidad'),
(3, 'vi', 'Gói phần mềm Pro', 'Gói phần mềm chuyên nghiệp'),
(3, 'en', 'Pro Software Package', 'Professional software package'),
(3, 'fr', 'Package logiciel Pro', 'Package logiciel professionnel'),
(3, 'de', 'Pro Software-Paket', 'Professionelles Software-Paket'),
(3, 'ja', 'Proソフトウェアパッケージ', 'プロフェッショナルソフトウェア'),
(3, 'es', 'Paquete de Software Pro', 'Paquete de software profesional');

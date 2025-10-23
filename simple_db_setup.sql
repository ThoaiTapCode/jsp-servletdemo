-- Tạo cơ sở dữ liệu
CREATE DATABASE IF NOT EXISTS multilang_product_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE multilang_product_db;

-- Tạo bảng Language
CREATE TABLE Language (
    LanguageID CHAR(2) PRIMARY KEY,
    Language VARCHAR(20) NOT NULL
);

-- Tạo bảng ProductCategory
CREATE TABLE ProductCategory (
    ProductCategoryID INT PRIMARY KEY AUTO_INCREMENT,
    CanBeShipped BIT(1) NOT NULL DEFAULT 1
);

-- Tạo bảng Product
CREATE TABLE Product (
    ProductID INT PRIMARY KEY AUTO_INCREMENT,
    Price DECIMAL(10,2) NOT NULL,
    Weight DECIMAL(4,2),
    ProductCategoryID INT NOT NULL,
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID)
);

-- Tạo bảng ProductCategoryTranslation
CREATE TABLE ProductCategoryTranslation (
    ProductCategoryID INT NOT NULL,
    LanguageID CHAR(2) NOT NULL,
    CategoryName VARCHAR(100) NOT NULL,
    PRIMARY KEY (ProductCategoryID, LanguageID),
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID),
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
);

-- Tạo bảng ProductTranslation
CREATE TABLE ProductTranslation (
    ProductID INT NOT NULL,
    LanguageID CHAR(2) NOT NULL,
    ProductName VARCHAR(100) NOT NULL,
    ProductDescription VARCHAR(100),
    PRIMARY KEY (ProductID, LanguageID),
    FOREIGN KEY (ProductID) REFERENCES Product(ProductID),
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
);

-- Thêm dữ liệu ngôn ngữ
INSERT INTO Language (LanguageID, Language) VALUES
('vi', 'Tieng Viet'),
('en', 'English'),
('fr', 'Francais'),
('de', 'Deutsch'),
('ja', 'Japanese'),
('es', 'Espanol');

-- Thêm danh mục sản phẩm
INSERT INTO ProductCategory (ProductCategoryID, CanBeShipped) VALUES
(1, 1),
(2, 1),
(3, 0);

-- Thêm bản dịch danh mục
INSERT INTO ProductCategoryTranslation (ProductCategoryID, LanguageID, CategoryName) VALUES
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
(3, 'es', 'Servicio Digital');

-- Thêm sản phẩm
INSERT INTO Product (ProductID, Price, Weight, ProductCategoryID) VALUES
(1, 599.99, 1.25, 1),
(2, 29.99, 0.20, 2),
(3, 99.99, NULL, 3);

-- Thêm bản dịch sản phẩm
INSERT INTO ProductTranslation (ProductID, LanguageID, ProductName, ProductDescription) VALUES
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
(3, 'es', 'Paquete de Software Pro', 'Paquete de software profesional');

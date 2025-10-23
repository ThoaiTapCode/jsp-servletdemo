package com.multilang.dao;

import com.multilang.model.Product;
import com.multilang.model.ProductCategory;
import com.multilang.model.Language;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Mock implementation của ProductDAO không cần database
 */
public class MockProductDAO {
    
    private static List<Language> languages;
    private static List<ProductCategory> categories;
    private static List<Product> products;
    private static Map<String, Map<Integer, String[]>> productTranslations;
    private static Map<String, Map<Integer, String>> categoryTranslations;
    
    static {
        initializeData();
    }
    
    private static void initializeData() {
        // Khởi tạo ngôn ngữ
        languages = new ArrayList<>();
        languages.add(new Language("vi", "Tiếng Việt"));
        languages.add(new Language("en", "English"));
        languages.add(new Language("fr", "Français"));
        languages.add(new Language("de", "Deutsch"));
        languages.add(new Language("ja", "日本語"));
        languages.add(new Language("es", "Español"));
        
        // Khởi tạo danh mục
        categories = new ArrayList<>();
        categories.add(new ProductCategory(1, true));
        categories.add(new ProductCategory(2, true));
        categories.add(new ProductCategory(3, false));
        
        // Khởi tạo bản dịch danh mục
        categoryTranslations = new HashMap<>();
        categoryTranslations.put("vi", new HashMap<>());
        categoryTranslations.put("en", new HashMap<>());
        categoryTranslations.put("fr", new HashMap<>());
        categoryTranslations.put("de", new HashMap<>());
        categoryTranslations.put("ja", new HashMap<>());
        categoryTranslations.put("es", new HashMap<>());
        
        categoryTranslations.get("vi").put(1, "Điện tử");
        categoryTranslations.get("vi").put(2, "Quần áo");
        categoryTranslations.get("vi").put(3, "Dịch vụ số");
        
        categoryTranslations.get("en").put(1, "Electronics");
        categoryTranslations.get("en").put(2, "Clothing");
        categoryTranslations.get("en").put(3, "Digital Service");
        
        categoryTranslations.get("fr").put(1, "Électronique");
        categoryTranslations.get("fr").put(2, "Vêtements");
        categoryTranslations.get("fr").put(3, "Service numérique");
        
        categoryTranslations.get("de").put(1, "Elektronik");
        categoryTranslations.get("de").put(2, "Kleidung");
        categoryTranslations.get("de").put(3, "Digitaler Service");
        
        categoryTranslations.get("ja").put(1, "電子機器");
        categoryTranslations.get("ja").put(2, "衣類");
        categoryTranslations.get("ja").put(3, "デジタルサービス");
        
        categoryTranslations.get("es").put(1, "Electrónicos");
        categoryTranslations.get("es").put(2, "Ropa");
        categoryTranslations.get("es").put(3, "Servicio Digital");
        
        // Khởi tạo sản phẩm
        products = new ArrayList<>();
        products.add(new Product(1, new BigDecimal("599.99"), new BigDecimal("1.25"), 1));
        products.add(new Product(2, new BigDecimal("29.99"), new BigDecimal("0.20"), 2));
        products.add(new Product(3, new BigDecimal("99.99"), null, 3));
        products.add(new Product(4, new BigDecimal("199.99"), new BigDecimal("0.50"), 1));
        products.add(new Product(5, new BigDecimal("49.99"), new BigDecimal("0.30"), 2));
        
        // Khởi tạo bản dịch sản phẩm
        productTranslations = new HashMap<>();
        productTranslations.put("vi", new HashMap<>());
        productTranslations.put("en", new HashMap<>());
        productTranslations.put("fr", new HashMap<>());
        productTranslations.put("de", new HashMap<>());
        productTranslations.put("ja", new HashMap<>());
        productTranslations.put("es", new HashMap<>());
        
        // Sản phẩm 1
        productTranslations.get("vi").put(1, new String[]{"Smartphone ABC", "Điện thoại thông minh cao cấp"});
        productTranslations.get("en").put(1, new String[]{"ABC Smartphone", "Premium smartphone device"});
        productTranslations.get("fr").put(1, new String[]{"Smartphone ABC", "Appareil smartphone premium"});
        productTranslations.get("de").put(1, new String[]{"ABC Smartphone", "Premium-Smartphone-Gerät"});
        productTranslations.get("ja").put(1, new String[]{"ABCスマートフォン", "プレミアムスマートフォン"});
        productTranslations.get("es").put(1, new String[]{"Smartphone ABC", "Dispositivo smartphone premium"});
        
        // Sản phẩm 2
        productTranslations.get("vi").put(2, new String[]{"Áo thun cotton", "Áo thun chất lượng cao"});
        productTranslations.get("en").put(2, new String[]{"Cotton T-shirt", "High quality cotton t-shirt"});
        productTranslations.get("fr").put(2, new String[]{"T-shirt en coton", "T-shirt en coton de haute qualité"});
        productTranslations.get("de").put(2, new String[]{"Baumwoll-T-Shirt", "Hochwertiges Baumwoll-T-Shirt"});
        productTranslations.get("ja").put(2, new String[]{"コットンTシャツ", "高品質コットンTシャツ"});
        productTranslations.get("es").put(2, new String[]{"Camiseta de algodón", "Camiseta de algodón de alta calidad"});
        
        // Sản phẩm 3
        productTranslations.get("vi").put(3, new String[]{"Gói phần mềm Pro", "Gói phần mềm chuyên nghiệp"});
        productTranslations.get("en").put(3, new String[]{"Pro Software Package", "Professional software package"});
        productTranslations.get("fr").put(3, new String[]{"Package logiciel Pro", "Package logiciel professionnel"});
        productTranslations.get("de").put(3, new String[]{"Pro Software-Paket", "Professionelles Software-Paket"});
        productTranslations.get("ja").put(3, new String[]{"Proソフトウェアパッケージ", "プロフェッショナルソフトウェア"});
        productTranslations.get("es").put(3, new String[]{"Paquete de Software Pro", "Paquete de software profesional"});
        
        // Sản phẩm 4
        productTranslations.get("vi").put(4, new String[]{"Laptop Gaming", "Laptop chơi game hiệu năng cao"});
        productTranslations.get("en").put(4, new String[]{"Gaming Laptop", "High performance gaming laptop"});
        productTranslations.get("fr").put(4, new String[]{"Ordinateur portable Gaming", "Ordinateur portable gaming haute performance"});
        productTranslations.get("de").put(4, new String[]{"Gaming Laptop", "Hochleistungs-Gaming-Laptop"});
        productTranslations.get("ja").put(4, new String[]{"ゲーミングノートPC", "高性能ゲーミングノートPC"});
        productTranslations.get("es").put(4, new String[]{"Laptop Gaming", "Laptop gaming de alto rendimiento"});
        
        // Sản phẩm 5
        productTranslations.get("vi").put(5, new String[]{"Quần jean", "Quần jean thời trang"});
        productTranslations.get("en").put(5, new String[]{"Jeans", "Fashion jeans"});
        productTranslations.get("fr").put(5, new String[]{"Jean", "Jean à la mode"});
        productTranslations.get("de").put(5, new String[]{"Jeans", "Mode-Jeans"});
        productTranslations.get("ja").put(5, new String[]{"ジーンズ", "ファッションジーンズ"});
        productTranslations.get("es").put(5, new String[]{"Vaqueros", "Vaqueros de moda"});
    }
    
    public List<Product> getAllProductsWithTranslation(String languageId) {
        List<Product> result = new ArrayList<>();
        
        for (Product product : products) {
            Product translatedProduct = new Product();
            translatedProduct.setProductId(product.getProductId());
            translatedProduct.setPrice(product.getPrice());
            translatedProduct.setWeight(product.getWeight());
            
            // Lấy bản dịch sản phẩm
            String[] translation = productTranslations.get(languageId).get(product.getProductId());
            if (translation != null) {
                translatedProduct.setProductName(translation[0]);
                translatedProduct.setProductDescription(translation[1]);
            } else {
                translatedProduct.setProductName("Product " + product.getProductId());
                translatedProduct.setProductDescription("Product description");
            }
            
            // Lấy danh mục với bản dịch
            ProductCategory category = new ProductCategory();
            category.setProductCategoryId(product.getProductCategoryId());
            category.setCanBeShipped(getCategoryById(product.getProductCategoryId()).isCanBeShipped());
            
            String categoryName = categoryTranslations.get(languageId).get(product.getProductCategoryId());
            category.setCategoryName(categoryName != null ? categoryName : "Category " + product.getProductCategoryId());
            
            translatedProduct.setProductCategory(category);
            result.add(translatedProduct);
        }
        
        return result;
    }
    
    public Product getProductWithTranslation(int productId, String languageId) {
        Product product = getProductById(productId);
        if (product == null) return null;
        
        Product translatedProduct = new Product();
        translatedProduct.setProductId(product.getProductId());
        translatedProduct.setPrice(product.getPrice());
        translatedProduct.setWeight(product.getWeight());
        
        // Lấy bản dịch sản phẩm
        String[] translation = productTranslations.get(languageId).get(productId);
        if (translation != null) {
            translatedProduct.setProductName(translation[0]);
            translatedProduct.setProductDescription(translation[1]);
        } else {
            translatedProduct.setProductName("Product " + productId);
            translatedProduct.setProductDescription("Product description");
        }
        
        // Lấy danh mục với bản dịch
        ProductCategory category = new ProductCategory();
        category.setProductCategoryId(product.getProductCategoryId());
        category.setCanBeShipped(getCategoryById(product.getProductCategoryId()).isCanBeShipped());
        
        String categoryName = categoryTranslations.get(languageId).get(product.getProductCategoryId());
        category.setCategoryName(categoryName != null ? categoryName : "Category " + product.getProductCategoryId());
        
        translatedProduct.setProductCategory(category);
        return translatedProduct;
    }
    
    public List<Language> getAllLanguages() {
        return new ArrayList<>(languages);
    }
    
    public List<ProductCategory> getAllProductCategoriesWithTranslation(String languageId) {
        List<ProductCategory> result = new ArrayList<>();
        
        for (ProductCategory category : categories) {
            ProductCategory translatedCategory = new ProductCategory();
            translatedCategory.setProductCategoryId(category.getProductCategoryId());
            translatedCategory.setCanBeShipped(category.isCanBeShipped());
            
            String categoryName = categoryTranslations.get(languageId).get(category.getProductCategoryId());
            translatedCategory.setCategoryName(categoryName != null ? categoryName : "Category " + category.getProductCategoryId());
            
            result.add(translatedCategory);
        }
        
        return result;
    }
    
    public List<Product> searchProducts(String searchTerm, String languageId) {
        return getAllProductsWithTranslation(languageId).stream()
                .filter(product -> 
                    product.getProductName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                    product.getProductDescription().toLowerCase().contains(searchTerm.toLowerCase()) ||
                    product.getProductCategory().getCategoryName().toLowerCase().contains(searchTerm.toLowerCase())
                )
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByCategory(int categoryId, String languageId) {
        return getAllProductsWithTranslation(languageId).stream()
                .filter(product -> product.getProductCategory().getProductCategoryId() == categoryId)
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, String languageId) {
        return getAllProductsWithTranslation(languageId).stream()
                .filter(product -> 
                    product.getPrice().compareTo(minPrice) >= 0 && 
                    product.getPrice().compareTo(maxPrice) <= 0
                )
                .collect(Collectors.toList());
    }
    
    public void deleteProduct(int productId) {
        products.removeIf(product -> product.getProductId() == productId);
        // Xóa bản dịch
        for (Map<Integer, String[]> langTranslations : productTranslations.values()) {
            langTranslations.remove(productId);
        }
    }
    
    public void insertProduct(Product product, Map<String, String[]> translations) {
        // Tạo ID mới
        int newId = products.stream().mapToInt(Product::getProductId).max().orElse(0) + 1;
        product.setProductId(newId);
        products.add(product);
        
        // Thêm bản dịch
        for (Map.Entry<String, String[]> entry : translations.entrySet()) {
            productTranslations.get(entry.getKey()).put(newId, entry.getValue());
        }
    }
    
    public void updateProduct(Product product, Map<String, String[]> translations) {
        // Cập nhật sản phẩm
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == product.getProductId()) {
                products.set(i, product);
                break;
            }
        }
        
        // Cập nhật bản dịch
        for (Map.Entry<String, String[]> entry : translations.entrySet()) {
            productTranslations.get(entry.getKey()).put(product.getProductId(), entry.getValue());
        }
    }
    
    private Product getProductById(int productId) {
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst()
                .orElse(null);
    }
    
    private ProductCategory getCategoryById(int categoryId) {
        return categories.stream()
                .filter(category -> category.getProductCategoryId() == categoryId)
                .findFirst()
                .orElse(null);
    }
}

package com.multilang.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Simple utility to test database connection and verify setup
 */
public class DatabaseTest {
    
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        
        try {
            // Test connection
            if (DatabaseConnection.testConnection()) {
                System.out.println("✅ Database connection successful!");
                
                // Test basic queries
                try (Connection conn = DatabaseConnection.getConnection()) {
                    // Test languages
                    try (Statement stmt = conn.createStatement();
                         ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM Language")) {
                        if (rs.next()) {
                            System.out.println("✅ Languages table: " + rs.getInt("count") + " languages found");
                        }
                    }
                    
                    // Test products
                    try (Statement stmt = conn.createStatement();
                         ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM Product")) {
                        if (rs.next()) {
                            System.out.println("✅ Products table: " + rs.getInt("count") + " products found");
                        }
                    }
                    
                    // Test categories
                    try (Statement stmt = conn.createStatement();
                         ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM ProductCategory")) {
                        if (rs.next()) {
                            System.out.println("✅ Categories table: " + rs.getInt("count") + " categories found");
                        }
                    }
                    
                    System.out.println("\n🎉 Database setup is complete and ready to use!");
                    System.out.println("You can now deploy the application to Tomcat.");
                    
                } catch (Exception e) {
                    System.err.println("❌ Error testing database queries: " + e.getMessage());
                }
                
            } else {
                System.err.println("❌ Database connection failed!");
                System.err.println("Please check:");
                System.err.println("1. MySQL server is running");
                System.err.println("2. Database 'multilang_product_db' exists");
                System.err.println("3. Username and password are correct");
                System.err.println("4. Database credentials in DatabaseConnection.java");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

package org.com.example.lab3;

import java.sql.*;
import java.util.logging.Logger;

class SQLInjectionExample {
    private static final Logger logger = Logger.getLogger(SQLInjectionExample.class.getName());

    public static void main(String[] args) {
        String userInput = "' OR '1'='1";

        // Sử dụng PreparedStatement thay vì concatenation
        String query = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:test", "sa", "");
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, userInput);  // Tham số được escape an toàn
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                logger.info("User found: " + rs.getString("username"));
            }
        } catch (SQLException e) {
            logger.severe("Database error: " + e.getMessage());
        }
    }
}

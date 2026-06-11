package org.com.example.lab3;

import java.util.logging.Logger;

class HardcodedCredentialsExample {
    private static final Logger logger = Logger.getLogger(HardcodedCredentialsExample.class.getName());

    public static void main(String[] args) {
        // Lấy thông tin từ biến môi trường (hoặc file cấu hình)
        String expectedUsername = System.getenv("APP_USERNAME");
        String expectedPassword = System.getenv("APP_PASSWORD");

        // Trong thực tế, username/password sẽ được nhập từ người dùng
        String userInputUsername = "admin";
        String userInputPassword = "123456";

        if (authenticate(userInputUsername, userInputPassword, expectedUsername, expectedPassword)) {
            logger.info("Access granted");
        } else {
            logger.warning("Access denied");
        }
    }

    private static boolean authenticate(String inputUser, String inputPass, String expectedUser, String expectedPass) {
        if (expectedUser == null || expectedPass == null) {
            logger.severe("Missing credentials in environment variables");
            return false;
        }
        return inputUser.equals(expectedUser) && inputPass.equals(expectedPass);
    }
}

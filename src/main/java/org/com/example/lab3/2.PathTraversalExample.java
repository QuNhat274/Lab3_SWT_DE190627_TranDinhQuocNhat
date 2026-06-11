package org.com.example.lab3;

import java.io.*;
import java.nio.file.*;
import java.util.logging.Logger;

class PathTraversalExample {
    private static final Logger logger = Logger.getLogger(PathTraversalExample.class.getName());
    private static final String BASE_DIR = "./safe_directory/";

    public static void main(String[] args) {
        String userInput = "secret.txt"; // Giả sử input từ người dùng

        try {
            // Chuẩn hóa và kiểm tra đường dẫn
            Path basePath = Paths.get(BASE_DIR).toRealPath();
            Path requestedPath = basePath.resolve(userInput).normalize();

            if (!requestedPath.startsWith(basePath)) {
                logger.warning("Path traversal attempt detected: " + userInput);
                return;
            }

            // Đọc file an toàn với try-with-resources
            try (BufferedReader reader = Files.newBufferedReader(requestedPath)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            logger.severe("Error reading file: " + e.getMessage());
        }
    }
}

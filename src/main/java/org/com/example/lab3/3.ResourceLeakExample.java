package org.com.example.lab3;

import java.io.*;
import java.nio.file.*;
import java.util.logging.Logger;

class ResourceLeakExample {
    private static final Logger logger = Logger.getLogger(ResourceLeakExample.class.getName());

    public static void main(String[] args) {
        Path filePath = Paths.get("data.txt");

        if (!Files.exists(filePath)) {
            logger.warning("File not found: " + filePath.toAbsolutePath());
            return;
        }

        // try-with-resources tự động đóng reader
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            logger.severe("Error reading file: " + e.getMessage());
        }
    }
}

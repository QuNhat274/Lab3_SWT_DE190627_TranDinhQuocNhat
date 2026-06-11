package org.com.example.lab3;

import java.util.Optional;
import java.util.logging.Logger;

class NullPointerExample {
    private static final Logger logger = Logger.getLogger(NullPointerExample.class.getName());

    public static void main(String[] args) {
        String text = null;
        
        // Cách 1: Kiểm tra null thủ công
        if (text != null && text.length() > 0) {
            System.out.println("Text is not empty");
        } else {
            logger.info("Text is null or empty");
        }
        
        // Cách 2: Dùng Optional (Java 8+)
        Optional<String> optionalText = Optional.ofNullable(text);
        if (optionalText.isPresent() && optionalText.get().length() > 0) {
            System.out.println("Text is not empty");
        }
    }
}

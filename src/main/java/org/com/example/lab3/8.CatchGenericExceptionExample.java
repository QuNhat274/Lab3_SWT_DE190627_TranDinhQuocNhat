package org.com.example.lab3;

import java.util.logging.Logger;

class CatchGenericExceptionExample {
    private static final Logger logger = Logger.getLogger(CatchGenericExceptionExample.class.getName());

    public static void main(String[] args) {
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            // Bắt cụ thể, log và xử lý
            logger.warning("Null pointer detected: " + e.getMessage());
            System.out.println("Cannot get length of null string");
        }
        // Các exception khác không bắt ở đây, để chúng lan truyền hoặc xử lý ở nơi khác
    }
}

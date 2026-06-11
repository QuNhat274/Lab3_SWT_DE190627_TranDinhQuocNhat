package org.com.example.lab3;

import java.util.logging.Logger;

class OvercatchingExceptionExample {
    private static final Logger logger = Logger.getLogger(OvercatchingExceptionExample.class.getName());

    public static void main(String[] args) {
        try {
            int[] arr = new int[5];
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Bắt exception cụ thể
            logger.warning("Array index out of bounds: " + e.getMessage());
            System.out.println("Index 10 is invalid for array of size 5");
        }
        
        // Nếu cần xử lý nhiều loại:
        try {
            // some code
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            // Multi-catch
            logger.severe("Error: " + e.getClass().getSimpleName());
        }
    }
}

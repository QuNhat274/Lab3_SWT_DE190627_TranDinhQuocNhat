package org.com.example.lab3;

class UnreachableCodeExample {
    public static int getNumber() {
        return 42;  // Chỉ giữ lại return
    }

    public static int getNumberWithLog() {
        int result = 42;
        System.out.println("Returning: " + result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(getNumber());
        System.out.println(getNumberWithLog());
    }
}

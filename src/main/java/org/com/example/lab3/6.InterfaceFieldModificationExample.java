package org.com.example.lab3;

// Cách 1: Dùng Enum
enum UserLimit {
    MAX_USERS(100);
    
    private final int value;
    UserLimit(int value) { this.value = value; }
    public int getValue() { return value; }
}

// Cách 2: Dùng final class (recommended)
final class Constants {
    private Constants() { } // Prevent instantiation
    
    public static final int MAX_USERS = 100;
    public static final String APP_NAME = "MyApp";
}

class InterfaceFieldModificationExample {
    public static void main(String[] args) {
        // Sử dụng: Constants.MAX_USERS
        System.out.println("Max users: " + Constants.MAX_USERS);
    }
}

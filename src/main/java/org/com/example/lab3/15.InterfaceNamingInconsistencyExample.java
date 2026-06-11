package org.com.example.lab3;

interface LoginHandler {
    boolean login(String username, String password);  // Có kiểu trả về
}

// Sử dụng đúng convention
class SimpleLoginHandler implements LoginHandler {
    @Override
    public boolean login(String username, String password) {
        // logic đăng nhập
        return true;
    }
}

class InterfaceNamingInconsistencyExample {
    public static void main(String[] args) {
        LoginHandler handler = new SimpleLoginHandler();
        boolean loggedIn = handler.login("admin", "123456");
        System.out.println("Login status: " + loggedIn);
    }
}

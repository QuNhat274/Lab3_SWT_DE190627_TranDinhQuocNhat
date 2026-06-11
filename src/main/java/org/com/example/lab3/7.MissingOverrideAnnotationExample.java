package org.com.example.lab3;

class Animal {
    void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    @Override
    void speak() {  // Đúng tên, trùng khớp
        System.out.println("Dog barks");
    }
}

class MissingOverrideAnnotationExample {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.speak();  // In ra "Dog barks" - đúng như mong đợi
    }
}

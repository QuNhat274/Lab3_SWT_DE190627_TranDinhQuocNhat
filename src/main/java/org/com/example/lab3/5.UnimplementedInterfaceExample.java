package org.com.example.lab3;

interface Drawable {
    void draw();
}

// Cách 1: Implement đầy đủ
class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

// Cách 2: Nếu chưa implement, đánh dấu abstract
abstract class AbstractCircle implements Drawable {
    // Có thể implement sau ở lớp con
}

class UnimplementedInterfaceExample {
    public static void main(String[] args) {
        Drawable drawable = new Circle();
        drawable.draw();
    }
}

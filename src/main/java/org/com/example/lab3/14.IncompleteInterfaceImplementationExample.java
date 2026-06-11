package org.com.example.lab3;

interface Shape {
    void draw();
    void resize();
}

// Cách 1: Implement đầy đủ
class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing square");
    }
    
    @Override
    public void resize() {
        System.out.println("Resizing square");
    }
}

// Cách 2: Dùng abstract class nếu chưa muốn implement hết
abstract class AbstractShape implements Shape {
    public abstract void draw();
    // resize() có thể implement sau ở lớp con
}

class IncompleteInterfaceImplementationExample {
    public static void main(String[] args) {
        Shape shape = new Square();
        shape.draw();
        shape.resize();
    }
}

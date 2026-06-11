package org.com.example.lab3;

class User {
    private String name;
    private int age;
    
    // Constructor với validation
    public User(String name, int age) {
        setName(name);
        setAge(age);
    }
    
    // Getter
    public String getName() { return name; }
    public int getAge() { return age; }
    
    // Setter với validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }
    
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Invalid age: " + age);
        }
        this.age = age;
    }
    
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class ViolationOfEncapsulationExample {
    public static void main(String[] args) {
        User user = new User("John Doe", 25);
        user.display();
    }
}

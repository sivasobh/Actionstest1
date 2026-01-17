package com.example.service;

public class GreetingService {

    public String greet(String name) {
        if (name == null || name.isEmpty()) {
            return "Hello, stranger!";
        }
        return "Hello, " + name + "!";
    }

    public String farewell(String name) {
        if (name == null || name.isEmpty()) {
            return "Goodbye!";
        }
        return "Goodbye, " + name + "!";
    }

    public int add(int a, int b) {
        return a + b;
    }
}

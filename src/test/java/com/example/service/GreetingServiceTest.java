package com.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GreetingServiceTest {

    private GreetingService greetingService;

    @BeforeEach
    public void setUp() {
        greetingService = new GreetingService();
    }

    @Test
    public void testGreetWithName() {
        String result = greetingService.greet("Alice");
        assertEquals("Hello, Alice!", result);
    }

    @Test
    public void testGreetWithoutName() {
        String result = greetingService.greet(null);
        assertEquals("Hello, stranger!", result);
    }

    @Test
    public void testGreetWithEmptyString() {
        String result = greetingService.greet("");
        assertEquals("Hello, stranger!", result);
    }

    @Test
    public void testFarewellWithName() {
        String result = greetingService.farewell("Bob");
        assertEquals("Goodbye, Bob!", result);
    }

    @Test
    public void testFarewellWithoutName() {
        String result = greetingService.farewell(null);
        assertEquals("Goodbye!", result);
    }

    @Test
    public void testAddPositiveNumbers() {
        int result = greetingService.add(5, 3);
        assertEquals(8, result);
    }

    @Test
    public void testAddNegativeNumbers() {
        int result = greetingService.add(-5, -3);
        assertEquals(-8, result);
    }

    @Test
    public void testAddZero() {
        int result = greetingService.add(0, 5);
        assertEquals(5, result);
    }
}

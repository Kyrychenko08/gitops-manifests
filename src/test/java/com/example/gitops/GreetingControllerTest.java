package com.example.gitops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingControllerTest {
    @Test
    void returnsGreeting() {
        GreetingController controller = new GreetingController();
        assertEquals("Hello from GitOps Lab 3 - Version 2!", controller.greeting());
    }
}

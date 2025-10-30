package org.example.reactive;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class KitchenService {

    public String prepareDishBlocking(String dish) {
        try {
            Thread.sleep(2000); // Simulate cooking delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "🍝 " + dish + " is ready!";
    }

}

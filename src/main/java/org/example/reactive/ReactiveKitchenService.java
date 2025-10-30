package org.example.reactive;

import java.time.Duration;

import io.quarkus.logging.Log;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReactiveKitchenService {

    public Uni<String> prepareDish(String dish) {
        // Kitchen works asynchronously (reactive delay)
        return Uni.createFrom()
                .item(() -> "🍝 " + dish + " is ready!")
                .onItem().delayIt().by(Duration.ofSeconds(2)) // Simulate cooking
                .invoke(() -> Log.infof("🔔 Bell rings! %s ready", dish));
    }
}

package org.example.reactive;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

import java.util.concurrent.CompletableFuture;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void testReactiveParallel() {
        var dishes = new String[] { "pizza", "roastedChicken", "lemonJuice" };

        var futures = new CompletableFuture[dishes.length];

        for (int i = 0; i < dishes.length; i++) {
            String dish = dishes[i];
            futures[i] = CompletableFuture.runAsync(() -> {
                given()
                        .when().get("/restaurant/reactive/" + dish)
                        .then()
                        .statusCode(200);
            });
        }

        // Wait for all to finish
        CompletableFuture.allOf(futures).join();
    }

    @Test
    void testImperativeParallel() {
        var dishes = new String[] { "pizza", "roastedChicken", "lemonJuice" };
        var futures = new CompletableFuture[dishes.length];

        for (int i = 0; i < dishes.length; i++) {
            String dish = dishes[i];
            futures[i] = CompletableFuture.runAsync(() -> {
                given()
                        .when().get("/restaurant/imperative/" + dish)
                        .then()
                        .statusCode(200);
            });
        }

        CompletableFuture.allOf(futures).join();
    }

}
package org.example.reactive;

import io.quarkus.logging.Log;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/restaurant")
public class ReactiveRestaurantResource {

    @Inject
    ReactiveKitchenService kitchen;

    @GET
    @Path("/reactive/{dish}")
    @Produces(MediaType.TEXT_PLAIN)
    public Uni<String> orderDish(@PathParam("dish") String dish) {
        Log.infof("Waiter took the order for %s", dish);
        // Waiter gives order and continues serving other tables
        return kitchen.prepareDish(dish)
                .onItem().transform(meal -> "Served: " + meal)
                .invoke(() -> Log.infof("✅ Waiter served the dish: %s", dish));
    }
}

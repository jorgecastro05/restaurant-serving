package org.example.reactive;

import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/restaurant")
public class RestaurantResource {

    @Inject
    KitchenService kitchen;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/imperative/{dish}")
    public String orderDish(@PathParam("dish") String dish) {
        // Waiter waits (blocking)
        Log.infof("Waiter took the order for %s", dish);
        String meal = kitchen.prepareDishBlocking(dish);
        Log.infof("✅ Waiter served the dish: %s", dish);
        return "Served: " + meal;
    }
}

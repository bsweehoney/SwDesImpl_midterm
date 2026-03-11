package main.java.nl.tudelft.jpacman.level;

import java.util.HashMap;
import java.util.Map;
import nl.tudelft.jpacman.board.Unit;

public class CollisionHandlerRegistry {

    private final Map<Class<? extends Unit>,
        Map<Class<? extends Unit>, CollisionInteractionMap.CollisionHandler<?, ?>>> handlers;

    public CollisionHandlerRegistry() {
        this.handlers = new HashMap<>();
    }

    public void addHandler(Class<? extends Unit> collider,
                           Class<? extends Unit> collidee,
                           CollisionInteractionMap.CollisionHandler<?, ?> handler) {

        handlers.computeIfAbsent(collider, k -> new HashMap<>())
                .put(collidee, handler);
    }

    public Map<Class<? extends Unit>,
        Map<Class<? extends Unit>, CollisionInteractionMap.CollisionHandler<?, ?>>> getHandlers() {
        return handlers;
    }

    public Map<Class<? extends Unit>,
        CollisionInteractionMap.CollisionHandler<?, ?>> getHandlerMap(Class<? extends Unit> collider) {
        return handlers.get(collider);
    }

    public boolean containsCollider(Class<? extends Unit> collider) {
        return handlers.containsKey(collider);
    }
}
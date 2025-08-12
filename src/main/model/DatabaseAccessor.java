package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Represents a component that has access to a (simulated) database
public class DatabaseAccessor {

    private static DatabaseAccessor instance;
    private List<Entity> entities;

    private String id;

    // EFFECTS: creates a DatabaseAccessor object with a random ID and empty list
    // of entities
    private DatabaseAccessor() {
        this.id = UUID.randomUUID().toString(); // create random ID
        this.entities = new ArrayList<>();
    }

    public static DatabaseAccessor getInstance() {
        if (instance == null) {
            instance = new DatabaseAccessor();
        }
        return instance;
    }

    // MODIFIES: this
    // EFFECTS: saves the given entity to the (simulated) database and prints
    // information
    public void saveEntity(Entity entity) {
        System.out.println(
                "DatabaseAccessor with ID '" + this.id + "' is storing entity of type '"
                        + entity.getClass().getSimpleName()
                        + "' with title: " + entity.getTitle());
        this.entities.add(entity);
    }

    public List<Entity> getEntities() {
        return entities;
    }

}

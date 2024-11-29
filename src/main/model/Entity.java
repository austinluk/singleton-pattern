package model;

// Represents an entity with a title
public abstract class Entity {

    protected String title;

    // EFFECTS: creates an entity object based on the provided title
    public Entity(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

}

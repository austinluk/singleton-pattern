package model;

public class Project extends Entity {

    private String owner;

    // EFFECTS: creates a project object based on the provided information
    public Project(String title, String owner) {
        super(title);
        this.owner = owner;
    }

    // EFFECTS: returns a formatted string containing all field values
    @Override
    public String toString() {
        return "Project{" +
                "owner='" + owner + "'" +
                ", title='" + title + "'" +
                '}';
    }
}

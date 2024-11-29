package model;

// Represents an issue with an associated project and assignee
public class Issue extends Entity {

    private Project project;
    private String assignee;

    // EFFECTS: creates an issue object based on the provided information
    public Issue(String title, Project project, String assignee) {
        super(title);
        this.project = project;
        this.assignee = assignee;
    }

    // EFFECTS: returns a formatted string containing all field values
    @Override
    public String toString() {
        return "Issue{" +
                "project=" + project +
                ", assignee='" + assignee + "'" +
                ", title='" + title + "'" +
                '}';
    }
}

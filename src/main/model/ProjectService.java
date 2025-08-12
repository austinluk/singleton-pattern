package model;

public class ProjectService {


    // MODIFIES: databaseAccessor
    // EFFECTS: saves the given project through the DatabaseAccessor
    public ProjectService() {
    }

    // MODIFIES: databaseAccessor
    // EFFECTS: saves the given project through the DatabaseAccessor
    public void addProject(Project project) {
        DatabaseAccessor.getInstance().saveEntity(project);
    }

    public DatabaseAccessor getDatabaseAccessor() {
        return DatabaseAccessor.getInstance();
    }
}

package model;

public class ProjectService {

    private DatabaseAccessor databaseAccessor;

    // EFFECTS: creates an instance of the ProjectService
    public ProjectService() {
        this.databaseAccessor = new DatabaseAccessor();
    }

    // MODIFIES: databaseAccessor
    // EFFECTS: saves the given project through the DatabaseAccessor
    public void addProject(Project project) {
        databaseAccessor.saveEntity(project);
    }

    public DatabaseAccessor getDatabaseAccessor() {
        return databaseAccessor;
    }
}

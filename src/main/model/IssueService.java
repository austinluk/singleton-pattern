package model;

// Represents a service for working with issues
public class IssueService {

    private DatabaseAccessor databaseAccessor;

    // EFFECTS: creates an instance of the IssueService
    public IssueService() {
        this.databaseAccessor = DatabaseAccessor.getInstance();
    }

    // MODIFIES: databaseAccessor
    // EFFECTS: saves the given issue through the DatabaseAccessor
    public void addIssue(Issue issue) {
        databaseAccessor.saveEntity(issue);
    }

    public DatabaseAccessor getDatabaseAccessor() {
        return databaseAccessor;
    }
}

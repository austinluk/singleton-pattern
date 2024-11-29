package ui;

import model.Issue;
import model.IssueService;
import model.Project;
import model.ProjectService;

public class Client {

    public static void main(String[] args) {
        ProjectService projectService = new ProjectService();
        IssueService issueService = new IssueService();

        Project project = new Project("CPSC 210 Bugs", "Alice");
        projectService.addProject(project);

        Issue issue = new Issue("Bug in Singleton lecture lab", project, "Bob");
        issueService.addIssue(issue);

        // IF WE HAD A SINGLETON, BOTH PRINT STATEMENTS WOULD PRINT THE SAME CONTENT
        System.out.println("\nProjectService's DB Accessor has:\n" +
                projectService.getDatabaseAccessor().getEntities());

        System.out.println("\nIssueService's DB Accessor has:\n" +
                issueService.getDatabaseAccessor().getEntities());
    }

}

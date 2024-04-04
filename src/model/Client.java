package model;

public class Client {

  public static void main(String[] args) {
    ProjectService projectService = new ProjectService();
    IssueService issueService = new IssueService();

    Project project = new Project("CPSC 210 Bugs", "Felix");
    projectService.addProject(project);

    Issue issue = new Issue("Bug in Singleton lecture lab", project, "Firas");
    issueService.addIssue(issue);

    System.out.println("\nProjectService's DB Accessor has:\n" +
      projectService.getDatabaseAccessor().getEntities());

    System.out.println("\nIssueService's DB Accessor has:\n" +
      issueService.getDatabaseAccessor().getEntities());
  }

}

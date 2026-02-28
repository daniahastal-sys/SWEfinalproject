/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package multimedia_workspace_system;

import java.util.ArrayList;

class Project {
    private String projectName;
    private String description;

    public Project(String projectName, String description) {
        this.projectName = projectName;
        this.description = description;
    }

    public String getProjectName() {
        return projectName;
    }

    @Override
    public String toString() {
        return "Project Name: " + projectName + " | Description: " + description;
    }
}

class CreativeUser {
    private String name;
    private ArrayList<Project> projects;

    public CreativeUser(String name) {
        this.name = name;
        this.projects = new ArrayList<>();
    }

    public void createProject(String projectName, String description) {
        projects.add(new Project(projectName, description));
        System.out.println("Project created successfully.");
    }

    public void deleteProject(String projectName) {
        projects.removeIf(project -> project.getProjectName().equals(projectName));
        System.out.println("Project deleted if existed.");
    }

    public void viewProjects() {
        if (projects.isEmpty()) {
            System.out.println("No projects available.");
        } else {
            System.out.println("Projects of " + name + ":");
            for (Project project : projects) {
                System.out.println(project);
            }
        }
    }

    public void countProjects() {
        System.out.println("Total Projects: " + projects.size());
    }
}

public class Main {
    public static void main(String[] args) {

        CreativeUser user = new CreativeUser("Ahmed");

        user.createProject("Video Editing", "YouTube intro video");
        user.createProject("Graphic Design", "Instagram post");

        user.viewProjects();
        user.countProjects();

        user.deleteProject("Graphic Design");

        user.viewProjects();
        user.countProjects();
    }
}
/**
 *
 * @author Astal & Halabi
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}

package com.jackson.serialization$deserialization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
   
class ProjectManager {

   String name;
   String id;

	public ProjectManager(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }

}

class ExampleJson2KtPOJO {

   String projectName;
   String projectStatus;
   List<String> teamMember;
   ProjectManager projectManager;
   
	public ExampleJson2KtPOJO(String projectName, String projectStatus, List<String> teamMember,
			ProjectManager projectManager) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamMember = teamMember;
		this.projectManager = projectManager;
	}


    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectStatus(String projectStatus) {
        this.projectStatus = projectStatus;
    }
    public String getProjectStatus() {
        return projectStatus;
    }
    
    public void setTeamMember(List<String> teamMember) {
        this.teamMember = teamMember;
    }
    public List<String> getTeamMember() {
        return teamMember;
    }
    
    public void setProjectManager(ProjectManager projectManager) {
        this.projectManager = projectManager;
    }
    public ProjectManager getProjectManager() {
        return projectManager;
    }
    
}



public class createPojoWithOpensourceTool {

	public static void main(String[] args) throws Throwable 
	{
		List<String>l1=new ArrayList<String>();
		l1.add("jhon");
		l1.add("steve");
		l1.add("deve");
		
		ProjectManager pM=new ProjectManager("Saroj", "23");
		
		ExampleJson2KtPOJO em=new ExampleJson2KtPOJO("orange","created",l1,pM);
		
		File f=new File("./pojo.json");
		ObjectMapper objM=new ObjectMapper();
		objM.writeValue(f, em);
		
		System.out.println(em.projectName);

	}

}

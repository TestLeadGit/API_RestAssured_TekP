package com.jackson.serialization$deserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Ninza
{
	private String createdBy;
	private int teamSize;
	private String projectName;
	private String status;
	
	//for deserialization we need an empty constructor so that it will write the data to json file
	private Ninza() {};
	
	public Ninza(String createdBy, int teamSize, String projectName, String status) {
		super();
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.projectName = projectName;
		this.status = status;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
}


public class run1_serialization 
{

	public static void main(String[] args) throws Throwable, DatabindException, IOException 
	{
		Ninza nObj=new Ninza("Saroj", 0, "Orange1", "Created");
		File f=new File("./ninza.json");
		
		ObjectMapper objMap=new ObjectMapper();
		objMap.writeValue(f, nObj);//careful here you have to pass userdefined business class object

	}

}

package com.jackson.serialization$deserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonPropertyOrder(
	
	value = {
			"createdBy",
			"projectName",      //here you can directly use without storing in value variable which is from another package 
			"status",          //like @JsonPropertyOrder({"createdBy","projectName","status","teamSize"}) and it will work
			"teamSize"
	}
	
	
	)

@JsonIgnoreProperties(
		value = {"teamSize"},allowSetters = true //here if you dont use value={"abc"} then no need of allowSetters=true
		)



class Ninza2
{
	private String projectName;
	
	@JsonProperty(value = "created By")
	
	private String createdBy;
	private String status;
	@JsonProperty(value = "team Size")	
	private int teamSize;
	
	private Ninza2() {}
	
	public Ninza2(String projectName, String createdBy, String status, int teamSize) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.status = status;
		this.teamSize = teamSize;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}
	
	
	
	
}
public class run3_serialization_with_jacksonannotation 
{
	public static void main(String[]args) throws Throwable
	{
		Ninza2 n=new Ninza2("Apple", "Saroj", "Created", 0);
		File f=new File("./ninza2New.json");
		ObjectMapper objMap=new ObjectMapper();
		objMap.writeValue(f, n);
	}

}

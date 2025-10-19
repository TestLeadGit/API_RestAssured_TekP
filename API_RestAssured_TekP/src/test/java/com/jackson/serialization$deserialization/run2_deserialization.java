package com.jackson.serialization$deserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class run2_deserialization 
{
	public static void main(String[]args) throws Throwable, DatabindException, IOException
	{
		ObjectMapper objMap=new ObjectMapper();
		File f=new File("./ninza.json");
		Ninza obj_read = objMap.readValue(f, Ninza.class);
		
		System.out.println(obj_read.getCreatedBy());
		System.out.println(obj_read.getProjectName());
		System.out.println(obj_read.getStatus());
		System.out.println(obj_read.getTeamSize());
		
	}

}

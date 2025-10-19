package com.sample.crud.withBdd;


import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;


public class SampleTestForCreateTest 
{
	@Test
	public void postDataToServer()
	{
		//This JSONObject class used to create the body using put method of collection/hashmap 
		JSONObject jsonObj=new JSONObject();
		
		jsonObj.put("createdBy", "Saroj");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", "0");
		jsonObj.put("projectName", "Orange_1");
		
		given().
		contentType(ContentType.JSON).
		body(jsonObj.toJSONString()).
		when().
		post("http://49.249.28.218:8091/addProject").
		then().
		assertThat().statusCode(201).
		log().all();

//		//To pass request body as pre-condition we need RequestSpecification Interface
//		RequestSpecification req=RestAssured.given();
//		req.contentType(ContentType.JSON);
//		req.body(jsonObj.toJSONString());
//		
//		//To validate and print the response body after doing crud operation we use post/put/patch method of RequestSpecification interface whose return type is response interface
//		Response resp = req.post("http://49.249.28.218:8091/addProject");
//		resp.then().log().all();
//		resp.then().statusCode(201);
	}

}

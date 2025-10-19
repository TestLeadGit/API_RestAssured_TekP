package com.sample.crud.withBdd;


import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;


public class SampleTestFor_Put_UpdateTest 
{
	@Test
	public void updateDataToServer()
	{
		//This JSONObject class used to create the body using put method of collection/hashmap which is from json-simple dependency
		JSONObject jsonObj=new JSONObject();
		
		jsonObj.put("createdBy", "Saroj");
		jsonObj.put("projectName", "Apple_12");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", "0");

		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).
		when().put("http://49.249.28.218:8091/project/NH_PROJ_015").
		then().assertThat().statusCode(200).log().all();
//		//To pass request body as pre-condition we need RequestSpecification Interface
//		RequestSpecification req=RestAssured.given();
//		req.contentType(ContentType.JSON);
//		req.body(jsonObj.toJSONString());
//		
//		//To validate and print the response body after doing crud operation we use post/put/patch method of RequestSpecification interface whose return type is response interface
//		Response resp = req.put("http://49.249.28.218:8091/project/NH_PROJ_011");
//		resp.then().statusCode(200);
//		resp.then().log().all();
	}

}

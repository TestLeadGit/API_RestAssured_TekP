package com.sample.crud.withBdd;


import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;


public class SampleTestFor_Patch_UpdateTest 
{
	@Test
	public void partialUpdateDataToServer()
	{
		//This JSONObject class used to create the body using put method of collection/hashmap which is from json-simple dependency
		JSONObject jsonObj=new JSONObject();
		
		jsonObj.put("createdBy", "deepak");
		jsonObj.put("projectName", "Apple_123");
		
		
		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).//precondition:what and all required except http method & uri(in postman also what ever you see in the radio buttons beside body all these are considered as pre-condition)
		when().patch("http://49.249.28.218:8091/project/NH_PROJ_015").//for execution it is required 
		then().assertThat().statusCode(200).log().all();//for validation

//		//To pass request body as pre-condition we need RequestSpecification Interface
//		RequestSpecification req=RestAssured.given();
//		req.contentType(ContentType.JSON);
//		req.body(jsonObj.toJSONString());
//		
//		//To validate and print the response body after doing crud operation we use post/put/patch method of RequestSpecification interface whose return type is response interface
//		Response resp = req.patch("http://49.249.28.218:8091/project/NH_PROJ_011");
//		resp.then().statusCode(200);
//		resp.then().log().all();
	}

}

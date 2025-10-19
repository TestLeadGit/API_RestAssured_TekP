package com.sample.crud.withoutBdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SampleTestForReadTest 
{
	@Test
	public void readDataFromServer()
	{
		//to enter the url
		Response resp = RestAssured.get("http://49.249.28.218:8091/projects");
		
		//to print the body in json object format
		System.out.println(resp.prettyPrint());
		
		//to do validation with status code 200
		resp.then().assertThat().statusCode(200);
		
		//to print the complete response body with header
		resp.then().log().all();
		
		//NOTE:[HERE IF YOU USE resp.asString() in line number 17 then complete body will converted to string and show in one line format as an array]
	}

}

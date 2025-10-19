package CHAPTER_7;

import java.util.Random;

import org.testng.annotations.Test;

import POJO_Utility.EmpPOJO_Lib;
import POJO_Utility.pojoLib;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class API_Chaining_Scenario2 
{
	@Test
	public void addEmployeeToProjectTest()
	{
		//create a random number to handle unique field i.e projectName
		Random ran=new Random();
		int ran_value = ran.nextInt(2000);
		
		//create body through Project POJO class
		pojoLib pObj=new pojoLib("Saroj", "Apple"+ran_value, "Created", 0);
		
		//API-1:create project and fetch project name
		Response resp = given().contentType(ContentType.JSON).body(pObj).
		when().post("http://49.249.28.218:8091/addProject");
		
		//fetch ProjectName thrugh jsonPath() of restassured class
		String proName = resp.jsonPath().get("projectName");
		System.out.println(proName);
		
		//API-2:add Employee to the project by projectName
		//STEP_1:create Employee through pojoclass of employee module
		
		EmpPOJO_Lib empObj=new EmpPOJO_Lib("Architect", "29/11/1998", "saroj@gmail.com", "user_"+ran_value, 10, "9871245876", proName, "ROLE_EMPLOYEE", "user_"+ran_value);
		
		given().contentType(ContentType.JSON).body(empObj).
		when().post("http://49.249.28.218:8091/employees").
		then().statusCode(201).log().all();
		
		
	}

}

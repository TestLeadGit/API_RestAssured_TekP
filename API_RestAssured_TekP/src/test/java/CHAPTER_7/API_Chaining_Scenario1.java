package CHAPTER_7;

import org.testng.annotations.Test;

import POJO_Utility.pojoLib;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class API_Chaining_Scenario1 
{
	@Test
	public void deleteProjectTest()
	{
		//get a random number for unique data like for projectName
		Random ran=new Random();
		int ran_value = ran.nextInt(2000);
		
		//get the body from project pojoclass object
		pojoLib pObj=new pojoLib("Saroj", "Orange_"+ran_value, "Created", 0);
		
		//API-1:Create a project & get the ProjID
		Response resp = given().contentType(ContentType.JSON).body(pObj)
				        .when().post("http://49.249.28.218:8091/addProject");
		String proID = resp.jsonPath().get("projectId");//jsonpath() of restassured used to handle simple request
		System.out.println(proID);
		
		//API-2:now delete the project using the ProjectID
		given().
		when().delete("http://49.249.28.218:8091/project/"+proID).
		then().assertThat().statusCode(204).log().all();

		
	}

}

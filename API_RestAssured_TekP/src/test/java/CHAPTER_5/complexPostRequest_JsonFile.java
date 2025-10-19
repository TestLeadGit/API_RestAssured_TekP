package CHAPTER_5;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

//way-3:Through JsonFile we can not add random number for unique values for complex request which is possible with POJO.


public class complexPostRequest_JsonFile 
{
	@Test
	public void complexPostRequest_JsonFileTest()
	{
		File fObj=new File("./project.json");
		
		given().contentType(ContentType.JSON).body(fObj).
		when().post("http://49.249.28.218:8091/addProject").
		then().assertThat().statusCode(201).log().all();
	}

}

package CHAPTER_8_TypesOfParameter;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class paramParameterTest 
{
	@Test
	public void formParamTest()
	{
		//By using post() we can make the sensitive data hide & works like form parameter
		given().param("projectId", "NH_PROJ_003").log().all().
		when().post("http://49.249.28.218:8091/project").
		then().statusCode(200).
		log().all();
		
		//By using get() we can make the sensitive data hide & works like query parameter		//
		given().param("projectId", "NH_PROJ_003").log().all().
		when().get("http://49.249.28.218:8091/project").
		then().statusCode(200).
		log().all();
		
	}

}

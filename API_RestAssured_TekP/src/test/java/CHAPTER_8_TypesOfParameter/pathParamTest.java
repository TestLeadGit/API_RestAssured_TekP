package CHAPTER_8_TypesOfParameter;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class pathParamTest 
{
	@Test
	public void pathParamTest()
	{
		given().pathParam("projectId", "NH_PROJ_003").
		when().get("http://49.249.28.218:8091/project/{projectId}").
		then().statusCode(200).
		log().all();
	}

}

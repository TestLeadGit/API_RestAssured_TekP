package CHAPTER_8_TypesOfParameter;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class formParamTest 
{
	@Test
	public void formParamTest()
	{
		given().formParam("projectId", "NH_PROJ_003").log().all().
		when().post("http://49.249.28.218:8091/project").
		then().//statusCode(200).
		log().all();
		
	}

}

package CHAPTER_8_TypesOfParameter;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class queryParameterTest 
{
	@Test
	public void queryParameterTest()
	{
		given().queryParam("teamSize", 0).log().all().
		when().get("http://49.249.28.218:8091/project").
		then().statusCode(200).
		log().all();
	}

}

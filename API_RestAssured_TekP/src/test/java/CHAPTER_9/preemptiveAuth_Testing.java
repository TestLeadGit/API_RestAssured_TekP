package CHAPTER_9;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class preemptiveAuth_Testing 
{
	@Test
	public void preemptiveAuth_TestingTest()
	{
		given().auth().preemptive().basic("rmgyantra","rmgy@9999").log().all().//here not en
		when().get("http://49.249.29.5:8091/login").
		then().
		log().all();
	}

}

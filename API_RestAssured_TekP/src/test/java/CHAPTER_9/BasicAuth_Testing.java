package CHAPTER_9;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class BasicAuth_Testing 
{
	@Test
	public void BasicAuth_TestingTest()
	{
		given().auth().basic("rmgyantra", "rmgy@9999").log().all().//here log().all() used to show the request header where you will find credential in key header is hidden(encoded) but in backend it is plain text
		when().get("http://49.249.29.5:8091/login").    //it is fireflink pay prject of tekP to show case thr basic auth
		then().
		log().all();
	}

}

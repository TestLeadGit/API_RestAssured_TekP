package CHAPTER_9;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class digestAuth_Testing 
{
	@Test
	public void digestAuth_TestingTest()
	{
		given().auth().digest("rmgyantra", "rmgy@9999").log().all().//here log().all() used to show the request header where you will find credential in key header is hidden(encoded) and also encrypted thrugh MD5 protocol.so more secued than basicAuth
		when().get("http://49.249.29.5:8091/login").
		then().
		log().all();
	}

}

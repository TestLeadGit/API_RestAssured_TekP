package CHAPTER_7;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class API_Chaining_Scenario3 
{
	@Test
	public void getPayrollInfoTest()
	{
		//API-1:be an authorized person by getting the authorization token because payroll information is a sensitive data
		Response resp = given().
		formParam("client_id", "ninza-client").
		formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM").
		formParam("grant_type", "client_credentials").
		
		when().post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp.then().log().all();
		
		//get the token
		
		String token = resp.jsonPath().get("access_token");
		System.out.println(token);
		
		//API-2:now get all payroll info using access_token
		
		given().auth().oauth2(token).
		when().get("http://49.249.28.218:8091/admin/payrolls").
		then().statusCode(200).log().all();
	
	}

}

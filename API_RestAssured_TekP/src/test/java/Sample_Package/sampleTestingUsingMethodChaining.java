package Sample_Package;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class sampleTestingUsingMethodChaining 
{
	@Test
	public void getRequestTest()
	{
		
		//here in RestAssured class all methods are static in nature and returing object of same or other class/interface 
//		  RestAssured.get("https://reqres.in/api/users?page=2").prettyPrint();//===>here getting only body
		//when you use then().log().all() instead of prettyPrint(); we will get response header ,body everything else we will get only body
		  RestAssured.get("https://reqres.in/api/users?page=2").then().log().all();//===>here getting only body

		
		
		
		/*
		 * Response resp = RestAssured.get("https://reqres.in/api/users?page=2");===>here we return type is response because it returns the object of response interface
		 * System.out.println(resp.prettyPrint());===>here we are calling prettyPrint() to print the body with that object;
		 */
	}

}

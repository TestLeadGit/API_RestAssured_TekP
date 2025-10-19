package CHAPTER_6;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class validateResponseBody 
{
	@Test
	public void validateResponseBody()
	{
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
		//capture the data from response body through jsonpath
		int data1 = resp.jsonPath().get("numberOfElements");
		System.out.println(data1);
		boolean data2 = resp.jsonPath().get("pageable.sort.empty");
		System.out.println(data2);
		String data3=resp.jsonPath().get("content[0].projectId");
		System.out.println(data3);
		
		//assert using restassured inbuilt validation method
		resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.empty", Matchers.equalTo(true));
//		resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_688"));//IT WILL FAIL BECAUSE IT IS KEEP ON CHANGING BECAUSE OTHERS MAY ADD DATA & INDEX OF ARRAY WILL CHANGE
		
		//assert using testng assertion
		Assert.assertEquals(data1, 20);
		Assert.assertEquals(data2, true);
//		Assert.assertEquals(data3, "NH_PROJ_696");
		
		//can able to catch all the value of a specific key present in array of objects
		ArrayList<String> values = resp.jsonPath().get("content.projectId");//resp.jsonPath().get("content[*].projectId"); is not allowed shows run time erroe
		System.out.println(values);
		
		//print each data separately from list
		for(String val:values)
		{
			System.out.println(val);
		}
	}

}

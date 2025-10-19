package CHAPTER_6;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class validateBodyFromComplexJSONpath_withCondition 
{
	@Test
	public void SampleTest()

	{
		//to capture the response
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
//		System.out.println(resp);//it will return fully qualified path because resp is an object so in nextline we have used asString() to convert response body to string
		ArrayList<String>list=JsonPath.read(resp.asString(), ".content[*].[?(@.projectId=='NH_PROJ_768')].projectName");
		String actualData = list.get(0);
		
		//Do TestNG assertion now for the request
		Assert.assertEquals(actualData, "og_328");
		
		System.out.println("======Validation Successful====");
	
	}
}

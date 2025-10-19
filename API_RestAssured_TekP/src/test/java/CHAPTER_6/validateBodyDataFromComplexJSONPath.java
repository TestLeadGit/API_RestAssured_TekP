package CHAPTER_6;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class validateBodyDataFromComplexJSONPath 
{
	@Test
	public void validateBodyDataFromComplexJSONPath()

	{
		//normal way to get a single value
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.empty", Matchers.equalTo(true));
		
		//normal way to handle multiple value without condition & regress(*) expression
		ArrayList<String> values = resp.jsonPath().get("content.projectId");//resp.jsonPath().get("content[*].projectId"); is not allowed shows run time erroe

		//jsonpath dependency way to catch multiple value with regress expression
		ArrayList<String> values1 = JsonPath.read(resp.asString(), ".content[*].projectId");//resp.jsonPath().get("content[*].projectId"); is not allowed shows run time erroe
        System.out.println(values1);
        
        //get each data one by one through for-loop from ArrayList
        
        for(String val:values1)
        {
        	System.out.println(val);
        }
		
	}
}

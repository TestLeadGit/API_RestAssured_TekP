package CHAPTER_5;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

//way-1:it can handle only simple post request & works similar to JsonObject

public class complexPostRequest_HashMapObject2 
{
	@Test
	public void complexPostRequest_HashMapObject2Test()
	{
		HashMap<String, Object> map=new HashMap<String, Object>();
		map.put("createdBy", "Saroj");
		map.put("status", "Created");
		map.put("projectName", "Alpha_1");
		map.put("teamSize", 0);
		
		given().contentType(ContentType.JSON).body(map).
		when().post("http://49.249.28.218:8091/addProject").
		then().assertThat().statusCode(201).log().all();


		
	}
	
	


}

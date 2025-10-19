package CHAPTER_5;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.lang.classfile.instruction.NewMultiArrayInstruction;
import java.util.Random;

//way-1:it can handle only simple post request
public class complexPostRequest_JsonObject 
{
	@Test
	public void complexPostRequest_JsonObjectTest()
	{
		Random r=new Random();
	    int va = r.nextInt(20);
		JSONObject jObj=new JSONObject();
		jObj.put("createdBy", "Saroj"+va);
		jObj.put("status", "Created");
		jObj.put("projectName", "Alpha"+va);
		jObj.put("teamSize", 0);
		
		given().contentType(ContentType.JSON).body(jObj).
		when().post("http://49.249.28.218:8091/addProject").
		then().log().all();


		
	}
	
	


}

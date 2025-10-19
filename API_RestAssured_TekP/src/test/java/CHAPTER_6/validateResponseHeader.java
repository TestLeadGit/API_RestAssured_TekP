package CHAPTER_6;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class validateResponseHeader 
{
	@Test
	public void validateResponseHeaderTest()
	{
		Response resp = given().get("http://49.249.28.218:8091/projects");
		resp.then().log().all();
		resp.then().contentType(ContentType.JSON);
		resp.then().statusCode(200);
		resp.then().statusLine("HTTP/1.1 200 ");
		resp.then().header("Transfer-Encoding", "chunked");
	}

}

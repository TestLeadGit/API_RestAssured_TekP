package CHAPTER_6;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class validateResponseTime 
{
	@Test
	public void validateResponseTime()
	{
		Response resp = given().get("http://49.249.28.218:8091/projects");
		long timeInMilisecond = resp.time();//time() for milisecond
		System.out.println(timeInMilisecond);
		long timeInSecond = resp.timeIn(TimeUnit.SECONDS);//time in Seconds
		System.out.println(timeInSecond);
		
		//validate ResponseTime
		
		//to check the response time is less than 2000L or not
		resp.then().assertThat().time(Matchers.lessThan(2000L));
		
		//to check the response time is greater than 200L or not
		resp.then().assertThat().time(Matchers.greaterThan(200L));
		
		//to check the response time is less than 2000L or greater than 200L
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(2000L)).and(Matchers.greaterThan(200L)));
//		resp.then().log().all();
//		resp.then().contentType(ContentType.JSON);
//		resp.then().statusCode(200);
//		resp.then().statusLine("HTTP/1.1 200 ");
//		resp.then().header("Transfer-Encoding", "chunked");
	}

}

package CHAPTER_13;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class WIRE_MOCK 
{
	@Test
	public void executeStub()
	{
		String reqBody="{\r\n"
				+ "\r\n"
				+ "\"debitCardNum\":\"1234567887654321\",\r\n"
				+ "\"cvv\":\"543\",\r\n"
				+ "\"expDate\":\"28/30\"\r\n"
				+ "\r\n"
				+ "}";
		given().contentType(ContentType.JSON).body(reqBody).
		when().post("http://localhost:9999/debitCard").
		then().log().all();
	}

}

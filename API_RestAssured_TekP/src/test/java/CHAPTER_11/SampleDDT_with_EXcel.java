package CHAPTER_11;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SampleDDT_with_EXcel 
{
	@Test(dataProvider = "getData")
	public void SampleTest(String projName,String status)
	{
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"Saroj\",\r\n"
				+ "  \"projectName\": \""+projName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		given().contentType(ContentType.JSON).body(reqBody).
		when().post("http://49.249.28.218:8091/addProject").
		then().log().all();
		
	}
	@DataProvider
	public Object[][] getData() throws Throwable
	{
		FileUtility_Work_with_Excel eLib=new FileUtility_Work_with_Excel();
		int row_count = eLib.getRowCountFromExcel("Project");
		System.out.println(row_count);
		Object[][] objArr=new Object[row_count][2];
		for(int i=0;i<row_count;i++)
		{
			objArr[i][0]=eLib.getDataFromExcel("Project", i, 0);
			objArr[i][1]=eLib.getDataFromExcel("Project", i, 1);

		}
		return objArr;
		
		
		
	}
	

}

package CHAPTER_5;

import java.io.File;
import java.io.IOException;
import java.util.Random;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Utility.SupplierForm;
import POJO_Utility.pojoLib;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

//way-4:Through POJO we can add random number for unique values for complex request which is not possible with JsonFile



public class complexPostRequest_POJO 
{

	public static void main(String[] args) throws Throwable
	{
		Random random=new Random();
		int ran_value = random.nextInt(0, 1500);
		System.out.println(ran_value);
		
		SupplierForm pObj=new SupplierForm("sasasasa"+ran_value,"Isabela","Alicia",9876123450L);
		
		given().contentType(ContentType.JSON).body(pObj).
		when().post("http://49.249.28.218:8081/AppServer/Sales_And_Inventory_System/pages/sup_transac.php?action=add").
		then().statusCode(200).log().all();
	   

		
	}

}

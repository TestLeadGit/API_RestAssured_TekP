package CHPTER_10;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class getPayrollInfoViaAESEncrypt 
{
	@Test
	public void Encrypt_decrypt() throws Throwable
	{
		String privateKey="Ac03tEam@j!tu_#1";
		String data="{ \"employee\": { \"empId\":\"NH_00155\", \"designation\": \"saroj\", \"dob\": \"23/09/1998\", \"email\": \"saroj@gmail.com\", \"empName\": \"saroj23\", \"experience\": 2, \"mobileNo\": \"6789012345\", \"project\": \"hrm\", \"role\": \"manager\", \"username\": “saroj23” }, \"basicPlusVda\": 2000, \"hra\": 2000, \"insurance\": 2000, \"lta\": 2000, \"lwf\": 2000, \"netPay\": 2000, \"payroll_id\": 1, \"pf\": 2000, \"pt\": 2000, \"stat_bonus\": 20000, \"status\": “Active” }";
	    
		EncryptAndDecryptUtility ed=new EncryptAndDecryptUtility();
		String jReqBody = ed.encrypt(data, privateKey);
		
		Response resp = given().body(jReqBody).
		when().put("http://49.249.28.218:8091/payroll");
		
		resp.then().log().all();
		
		String resp_body = ed.decrypt(resp.getBody().asString(), privateKey);
		System.out.println(resp_body);
		
		
	
	
	
	}

}

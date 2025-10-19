package CHAPTER_7;

import static io.restassured.RestAssured.*;

import java.sql.Driver;
import java.util.LinkedHashMap;
import java.util.Random;

import com.backendTesting.A;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromeDriverManager;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Scenario_4_createOrderWithPaymentNimbble 
{
	public static void main(String[] args) 
	{
		 baseURI = "https://api.nimbbl.tech/";
		System.out.println("=========Authorization POST Request==========");
		String accessKey="access_key_pKx7rWVgVpbXQvq2";
		String accessSecret="access_secret_DX3w55VKAkXbx7aB";
		
		String authorizationonRequestBody="{ \"access_key\": \""+accessKey+"\",\"access_secret\": \""+accessSecret+"}";
		Response authorizationResponseBody = given().body(authorizationonRequestBody).contentType(ContentType.JSON).post("api/v3/generate-token");
		
		authorizationResponseBody.then().log().all();
		
		String bearerToken=authorizationResponseBody.jsonPath().getString("token");
		
		System.out.println("=========Create an Order POST Request==========");
		String InvoiceId="inv_"+new Random().nextInt();
		String createOrderRquestBody="{\"amount_before_tax\": 2100,\r\n"
				+ "  \"tax\": 105,\r\n"
				+ "  \"total_amount\": 2205,\r\n"
				+ "  \"user\": {\r\n"
				+ "    \"email\": \"wonderwoman@themyscira.gov\",\r\n"
				+ "    \"first_name\": \"Diana\",\r\n"
				+ "    \"last_name\": \"Prince\",\r\n"
				+ "    \"country_code\": \"+91\",\r\n"
				+ "    \"mobile_number\": \"9876543210\"\r\n"
				+ "  },\r\n"
				+ "  \"shipping_address\": {\r\n"
				+ "    \"address_1\": \"1080 Beach Mansion\",\r\n"
				+ "    \"street\": \"Magic Beach Drive\",\r\n"
				+ "    \"landmark\": \"Opposite Magic Mountain\",\r\n"
				+ "    \"area\": \"Elyria\",\r\n"
				+ "    \"city\": \"Atlantis\",\r\n"
				+ "    \"state\": \"Castalia\",\r\n"
				+ "    \"pincode\": \"100389\",\r\n"
				+ "    \"address_type\": \"Beach House\",\r\n"
				+ "    \"label\": \"Sunny Home\"\r\n"
				+ "  },\r\n"
				+ "  \"billing_address\": {\r\n"
				+ "    \"address_1\": \"1080 Beach Mansion\",\r\n"
				+ "    \"street\": \"Magic Beach Drive\",\r\n"
				+ "    \"landmark\": \"Opposite Magic Mountain\",\r\n"
				+ "    \"area\": \"Elyria\",\r\n"
				+ "    \"city\": \"Atlantis\",\r\n"
				+ "    \"state\": \"Castalia\",\r\n"
				+ "    \"pincode\": \"100389\",\r\n"
				+ "    \"address_type\": \"Beach House\",\r\n"
				+ "    \"label\": \"Sunny Home\"\r\n"
				+ "  },\r\n"
				+ "  \"currency\": \"INR\",\r\n"
				+ "  \"invoice_id\": \""+InvoiceId+"\",\r\n"
				+ "  \"referrer_platform\": \"string\",\r\n"
				+ "  \"referrer_platform_version\": \"string\",\r\n"
				+ "  \"ip_address\": \"106.201.232.161\",\r\n"
				+ "  \"merchant_shopfront_domain\": \"https://merchant-shopfront.example.com\",\r\n"
				+ "  \"offer_enabled\": false,\r\n"
				+ "  \"validate_order_line_item\": false,\r\n"
				+ "  \"order_line_items\": [\r\n"
				+ "    {\r\n"
				+ "      \"sku_id\": \"item_2783027490\",\r\n"
				+ "      \"title\": \"Best Sliced Alphonso Mango\",\r\n"
				+ "      \"description\": \"The Alphonso mango is a seasonal fruit harvested from mid-April through the end of June. The time from flowering to harvest is about 90 days, while the time from harvest to ripening is about 15 days.The fruits generally weigh between 150 and 300 grams (5.3 and 10.6 oz), have a rich, creamy, tender texture and delicate, non-fibrous, juicy pulp. As the fruit matures, the skin of an Alphonso mango turns golden-yellow with a tinge of red across the top of the fruit\",\r\n"
				+ "      \"image_url\": \"https://en.wikipedia.org/wiki/Alphonso_mango#/media/File:Alphonso_mango.jpg\",\r\n"
				+ "      \"rate\": 1050,\r\n"
				+ "      \"quantity\": \"2\",\r\n"
				+ "      \"amount_before_tax\": \"2100.00\",\r\n"
				+ "      \"tax\": \"105.00\",\r\n"
				+ "      \"total_amount\": \"2205.00\",\r\n"
				+ "      \"serial_numbers\": [\r\n"
				+ "        \"359043372654548\",\r\n"
				+ "        \"359043371395481\"\r\n"
				+ "      ]\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"bank_account\": {\r\n"
				+ "    \"account_number\": \"10038849992883\",\r\n"
				+ "    \"name\": \"Diana Prince\",\r\n"
				+ "    \"ifsc\": \"ICIC0000011\"\r\n"
				+ "  },\r\n"
				+ "  \"custom_attributes\": {\r\n"
				+ "    \"name\": \"Diana\",\r\n"
				+ "    \"place\": \"Themyscira\",\r\n"
				+ "    \"animal\": \"Jumpa\",\r\n"
				+ "    \"thing\": \"Tiara\"}";
		 Response createOrderResponseBody = given().header("Authorization","Bearer"+bearerToken).
				                      body(createOrderRquestBody).contentType(ContentType.JSON).
				                      post("api/v3/create-order");
		 createOrderResponseBody.then().log().all();
		 
		 String orderID=createOrderResponseBody.jsonPath().get("order_id");
		 String userToken=createOrderResponseBody.jsonPath().get("user.token");
		 
		 System.out.println("=========initiate Payment Request==========");
		 LinkedHashMap<String, String>initiatePaymentHeader=new LinkedHashMap<String, String>();
		 initiatePaymentHeader.put("Authorization","Bearer"+bearerToken);
		 initiatePaymentHeader.put("x-nimble-user-token", userToken);
		 String initiatePaymentRequestBody="{\r\n"
		 		+ "  \"order_id\": \""+orderID+"\",\r\n"
		 		+ "  \"callback_url\": \"https://mangoseller.awesome/transaction-response\",\r\n"
		 		+ "  \"payment_mode_code\": \"net_banking\",\r\n"
		 		+ "  \"bank_code\": \"hdfc\"\r\n"
		 		+ "}";
		 Response initiatePaymentResponseBody = given().headers(initiatePaymentHeader).body(initiatePaymentRequestBody).contentType(ContentType.JSON).post("api/v3/initiate-payment");
		 initiatePaymentResponseBody.then().log().all();
		 String redrirectUrlq = initiatePaymentResponseBody.jsonPath().get("next[0].url");
		 String TransactionID=initiatePaymentResponseBody.jsonPath().get("transaction_id");
		 
		 System.out.println("Transaction_ID:"+TransactionID);
		 System.out.println("Redirect url:"+redrirectUrlq);
		 
		 System.out.println("========webHook payment confirmation========");
		 
		 WebDriverManager.chromedriver().setup();
//		 WebDriver driver=new ChromeDri
		
         
		
		
	}

}

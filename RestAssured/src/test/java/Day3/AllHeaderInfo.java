package Day3;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class AllHeaderInfo {
	@Test(priority = 2)
	void TestHeadersmultiple() {
		
		Response res = 
		given()
		.when()
		.get("https://www.google.com");
		Headers myheaders =res.getHeaders();
		for(Header hd:myheaders ) {
			System.out.println(hd.getName()+" ======  "+hd.getValue());
		}
		
	}
		

}

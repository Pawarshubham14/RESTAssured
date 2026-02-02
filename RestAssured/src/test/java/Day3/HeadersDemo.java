package Day3;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class HeadersDemo {
	@Test(priority = 1)
	void TestHeaders() {
		
		given()
		.when()
		.get("https://www.google.com")
		.then()
		.header("Content-Type","text/html; charset=ISO-8859-1")
		.header("Server","gws")
		.header("Cache-Control", "private, max-age=0");
		
	}
	//getting the single header value
	

	@Test(priority = 2)
	void TestHeadersmultiple() {
		
		Response res = 
		given()
		.when()
		.get("https://www.google.com");
		String headervalue =res.getHeader("Content-Type");
		System.out.println(headervalue);
	}
		
	

}

package Day3;


import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class cookiesDemo {
	//need to fail the test because the every time the value of cookie changing 
	//@Test(priority = 1)
	void testCookies() {
		given()
		.when()
		.get("https://www.google.com")
		.then()
		.cookie("AEC","AaJma5s5VJx1P46TNm2fqv6MzlApg6c92cabl6mCbRFeMTopxl_Q7wSmOQ")
		.log().all();
	}
	
	@Test(priority = 2)
	void getcookieinfo() {
		Response res =
		given()
		.when()
		.get("https://www.google.com");
		
		//Single cookie info
		
		///String cookie_value = res.getCookie("AEC");
		//System.out.println("the value of cookie is"+cookie_value);
		
		
		//Get all the cookie info 
		
		Map<String, String> cookies_values = res.getCookies();
		System.out.println(cookies_values.keySet());
		for(String k: cookies_values.keySet()) {
			String cookie_values = res.getCookie(k);
			System.out.println(k+"" + cookies_values);
		}
	}

}

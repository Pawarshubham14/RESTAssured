package Day4;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;

public class validateJsonResponce {
	
	@Test(priority =1)
	void testjsonresponce() {
		
		
		//Approach 1
		
		given()
		.contentType("contentType.JSON")
		.when()
		.get("http://localhost:3000/products")
		.then().statusCode(200)
		.body("[2].name",equalTo("Dell Laptop"));
		}
	@Test(priority = 2) 
	void testjsonresponce1() {
		
		//Approach 2
		
		given()
		.contentType("contentType.JSON")
		.when()
		.get("http://localhost:3000/products")
		.then()
		.statusCode(200)
		.body("[2].price.toString()",equalTo("55999"));
	}
      

}

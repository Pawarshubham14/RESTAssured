package Day1;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;


public class HttpRequest {
	int id;
	@Test(priority =1)
	void Getrequest() {
		given()
		.contentType("application/json")
		.when()
		.get("https://jsonplaceholder.org/posts")
		
		.then()
		.log().all()
		.statusCode(200);
	
	}
	@Test(priority =2)
	void CreateUser() {
		HashMap data = new HashMap();
		data.put("name","shubham");
		data.put("job","QA");
		
		
		id = given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("https://jsonplaceholder.typicode.com/users")
		.jsonPath().getInt("id");
		
		//.then()
		//.statusCode(201)
		//.log().all();
	}
	@Test(priority = 3, dependsOnMethods=("CreateUser"))
	void updateUser() {
		HashMap data = new HashMap();
		data.put("name","shubham p");
		data.put("job","QA-automation=");
		
		 given()
				.contentType("application/json")
				.body(data)
				
				.when()
				.put("https://jsonplaceholder.typicode.com/users"+id)
				
				.then()
				.statusCode(201)
				.log().all();
	}

}

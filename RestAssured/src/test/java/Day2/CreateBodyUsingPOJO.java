package Day2;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.testng.annotations.Test;

import static io.restassured.matcher.RestAssuredMatchers.*;

public class CreateBodyUsingPOJO {
	String id;
	
	// using pojo (plain old java object
		@Test(priority = 1)
		public void TestPostpojo() {
			
			Pojo_post data = new Pojo_post();
			data.setName("scott");
			data.setActive("true");
			String gradesarr[] = {"2","3","4"};
			data.setGrades(gradesarr);
		
			
			
			id =
			given()
			.contentType("application/json")
			.body(data)
			.when()
			.post("http://localhost:3000/students")
			.then()
			.statusCode(201)
			.body("name",equalTo("scott"))
			.body("active",equalTo( "true"))
			.log().all()
			.extract().path("id");
			System.out.println("Generated ID = " + id);
		}
		
		@Test(priority = 2)
		void DeleteTest() {
			given()
			.when()
			.delete("http://localhost:3000/students/" +id)
			.then()
			.statusCode(200);
		}

}

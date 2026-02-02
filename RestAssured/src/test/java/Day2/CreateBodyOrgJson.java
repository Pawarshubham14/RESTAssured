package Day2;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import static io.restassured.matcher.RestAssuredMatchers.*;

import org.json.JSONObject;

import org.testng.annotations.Test;

public class CreateBodyOrgJson {
	String id;
	
	//Create body using org.json library
		@Test(priority = 1)
		public void TestPostOrgjsonLibrary() {
			
			JSONObject data =new JSONObject();
			data.put("name","scott");
			data.put("active","true");
			String gradearr[] = {"3","4","5"};
			data.put("grades",gradearr);
			
			
			
			id =
			given()
			.contentType("application/json")
			.body(data.toString())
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

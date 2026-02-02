package Day2;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class CreateBodyUsingExternalJson {
	String id;
	
	
	 //using external json file 
		@Test(priority = 1)
		public void Testexternaljsonfile () throws FileNotFoundException {
			
			File F = new File(".\\Body.json");
			
			FileReader fr = new FileReader(F);
			
			JSONTokener JT = new JSONTokener(fr);
			
			JSONObject data = new JSONObject(JT);
			
		
			
			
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

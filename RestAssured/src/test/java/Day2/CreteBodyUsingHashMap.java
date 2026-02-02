package Day2;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;




public class CreteBodyUsingHashMap {
	
	String id;
	//Create using HashMap
	
	@Test
	public void TestPost() {
		
		HashMap data = new HashMap();
		data.put("name", "scott");
		data.put("active", "true");
		String gradesarr[]= {"2","4","5"};
		data.put("grades", gradesarr);
		
		
		
		given()
		.contentType("application/json")
		.body(data)
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201)
		.body("name",equalTo("scott"))
		.log().all();
		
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

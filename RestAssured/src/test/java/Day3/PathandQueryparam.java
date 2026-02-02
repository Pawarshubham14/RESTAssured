package Day3;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class PathandQueryparam {
	@Test
	void testpathandquery() {
		http://localhost:3000/students
		
		given()
		.pathParam("mypath","students")
		.queryParam("active","true")
		.queryParam("id", 1)
		
		.when()
		.get("http://localhost:3000/{mypath}")
		.then()
		.statusCode(200)
		.log().all();
	}

}

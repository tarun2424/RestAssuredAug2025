package demo1;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class DeleteTest {

	@Test
	public void delete_test() {
		given()
			.accept(ContentType.JSON)
			.header("api-key","special-key")
		.when()
			.delete("https://petstore.swagger.io/v2/pet/9223372036854766610")
		.then()
			.statusCode(200)
			.log().all();
	}
}

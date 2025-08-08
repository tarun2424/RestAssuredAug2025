package demo1;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

public class ExtractExample {
	
	@Test
	public void test_extraction() {
	// First retrieving the value of newly created petID from the post response	
		baseURI = "https://petstore.swagger.io/v2";
		File jsonDataFile = new File("src/test/resources/payloads/Example1.json");
		Long petId = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(jsonDataFile)
		.when()
			.post("/pet")
		.then()
			.extract()
			.path("id");
		
		//Then pass it to the delete request
		
		given()
		.accept(ContentType.JSON)
		.header("api-key","special-key")
		.pathParam("petId1", petId)
		.log().all()
	.when()
		.delete("https://petstore.swagger.io/v2/pet/{petId1}")
	.then()
		.log().all();
	}
	}
	

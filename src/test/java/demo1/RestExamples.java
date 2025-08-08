package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import io.restassured.builder.*;
import io.restassured.specification.*;

public class RestExamples {
	//Checking the count or size
	@Test
	public void test_size() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.body("data.first_name",hasSize(6) )
			.log().all();
	}
	
	//To Check value present in headers
	@Test
	public void test_responseHeaderdata() {
		given()
			.when()
				.get("https://reqres.in/api/users?page=2")
			.then()
				.assertThat()
				.statusCode(200)
			.and()	
				.contentType(ContentType.JSON)
			.and()
				.header("Connection", equalTo("keep-alive"))
			.log().all();
	}
	
	//query parameter
	@Test
	public void test_queryParam() {
		given()
			.queryParam("page", "2")
			.log().all()
		.when()
			.get("https://reqres.in/api/users")
		.then()
			.assertThat()
			.body("data[0].first_name", equalTo("Michael"))
			.log().all();
	}

	//Create Data Provider
	
	@DataProvider(name="ObjectIDs")
	public Object[][] createTestData(){
		return new Object[][] {
			{2,3,7},
			{4,6,8},
			{5,7,9}
		};
	}
	
	//Passing values to the parameters from DataProvider
	@Test(dataProvider="ObjectIDs")
	public void test_DataDriven(int a, int b, int c) {
		given()
			.queryParam("id",a)
			.queryParam("id",b)
			.queryParam("id",c)
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
	
	//Response Specification Builder
	ResponseSpecification checkStatusAndContentType = new ResponseSpecBuilder()
												.expectStatusCode(200)
												.expectContentType(ContentType.JSON).build();
	
	@Test
	public void test_usingRespSpec() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.spec(checkStatusAndContentType)
		.and()
			.body("data[0].first_name", equalTo("Michael"))
			.log().all();
	}
					
}

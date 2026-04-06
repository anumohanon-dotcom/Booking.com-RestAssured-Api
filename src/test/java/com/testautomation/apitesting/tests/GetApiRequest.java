package com.testautomation.apitesting.tests;

import org.testng.Assert;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

public class GetApiRequest {
	
	RestAssured baseUri="https://restful-booker.herokuapp.com/booking";
	
	@Test
	public void getAllBookings()
	{
		//Responseresponse=
		RestAssured.given()
		.contentType(ContentType.JSON)
		.baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
		.get()
		.then()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.contentType(ContentType.JSON)
		.header("Content-Type", "application/json; charset=utf-8")
		.body("bookingid", hasItem(30000));
		//.extract()
		//.response();
		
		//Assert.assertTrue(response.getBody().asString().contains("\"bookingid\": 3"));
		
		
		
	}

	
}
	
	
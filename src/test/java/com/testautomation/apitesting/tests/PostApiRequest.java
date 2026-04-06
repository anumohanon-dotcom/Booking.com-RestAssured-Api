package com.testautomation.apitesting.tests;

import org.testng.annotations.Test;
import org.json.JSONObject;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class PostApiRequest {
	@Test
	public void CreateBooking()
	{
		JSONObject booking=new JSONObject();
		
		JSONObject bookingdate=new JSONObject();
		booking.put("firstname","Mary");
		booking.put("lastname","Jones");
		booking.put("totalprice",341);
		booking.put("depositpaid",false);
		booking.put("bookingdates",bookingdate);
		bookingdate.put("checkin","2020-10-01");
		bookingdate.put("checkout","2025-11-07");
		booking.put("additionalneeds","Breakfast");
		
		RestAssured
		.given()
		.baseUri("https://restful-booker.herokuapp.com/booking")
		.contentType(ContentType.JSON)
		.body(booking.toString())
		
		.when()
		.post()
		.then()
		.statusCode(201);
		
		
	}}
		
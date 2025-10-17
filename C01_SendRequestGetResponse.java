package com.api.test;


import io.restassured.RestAssured;
import io.restassured.response.Response;

public class C01_SendRequestGetResponse {

public static void main(String[] args){

    Response response = RestAssured.get("https://reqres.in/api/users?page=2");

response.prettyPrint();

int statusCode = response.statusCode();
System.out.println("statusCode = " + statusCode);
System.out.println(response.statusLine());
System.out.println(response.getContentType());
System.out.println(response.time());
System.out.println(response.header("server"));
System.out.println("All Headers:");
System.out.println(response.headers());



}


}


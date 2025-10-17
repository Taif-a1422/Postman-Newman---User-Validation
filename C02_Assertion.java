package com.api.test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

public class C02_Assertion {

    @Test
    void assertionTest() {
        Response response = RestAssured.get("https://reqres.in/api/users?page=2");
        Assertions.assertEquals(200, response.statusCode());

        Assertions.assertTrue(response.contentType().contains("application/json"));

        Assertions.assertEquals("HTTP/1.1 200 OK", response.statusLine());

        Assertions.assertEquals("cloudflare", response.header("server"));
        Assertions.assertEquals("keep-alive", response.header("connection"));
        List<Map<String, Object>> users = response.jsonPath().getList("data");
        Assertions.assertEquals(6, users.size());

        Map<String, Object> lastUser = users.get(users.size() - 1);
        String lastFirstName = lastUser.get("first_name").toString();
        Assertions.assertEquals("Rachel", lastFirstName);
    }
}

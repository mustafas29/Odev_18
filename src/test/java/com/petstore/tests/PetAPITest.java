package com.petstore.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.path.xml.XmlPath.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.http.ContentType.JSON;

public class PetAPITest {
    
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }
    
    @Test(priority = 1)
    public void addNewPetToStore() {
        // Given
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", 1001);
        requestBody.put("name", "doggie");
        requestBody.put("status", "available");
        
        // When
        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .post("/pet");
                
        // Then
        response.then()
            .statusCode(200)
            .body("id", equalTo(1001))
            .body("name", equalTo("doggie"))
            .body("status", equalTo("available"));
            
        System.out.println("Pet başarıyla eklendi. Pet ID: " + response.jsonPath().getInt("id"));
    }
    
    @Test(priority = 2)
    public void getPetById() {
        // Given
        int petId = 1001;
        
        // When
        Response response = given()
                .pathParam("petId", petId)
            .when()
                .get("/pet/{petId}");
                
        // Then
        response.then()
            .statusCode(200)
            .body("id", equalTo(petId))
            .body("name", equalTo("doggie"))
            .body("status", equalTo("available"));
            
        System.out.println("Pet bilgileri başarıyla getirildi: " + response.asString());
    }
    
    @Test(priority = 3)
    public void updatePetStatus() {
        // Given
        int petId = 1001;
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", petId);
        requestBody.put("name", "doggie");
        requestBody.put("status", "sold");
        
        // When
        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .put("/pet");
                
        // Then
        response.then()
            .statusCode(200)
            .body("id", equalTo(petId))
            .body("status", equalTo("sold"));
            
        System.out.println("Pet durumu güncellendi. Yeni durum: sold");
    }
    
    @Test(priority = 4)
    public void deletePet() {
        // Given
        int petId = 1001;
        
        // When
        Response response = given()
                .pathParam("petId", petId)
            .when()
                .delete("/pet/{petId}");
                
        // Then
        response.then()
            .statusCode(200)
            .body("code", equalTo(200))
            .body("message", equalTo(String.valueOf(petId)));
            
        System.out.println("Pet başarıyla silindi. Pet ID: " + petId);
    }
}

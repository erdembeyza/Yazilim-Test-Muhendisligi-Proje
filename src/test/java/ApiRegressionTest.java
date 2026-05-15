import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiRegressionTest {

    @BeforeAll
    public static void setup() {
        // Reqres servisi bizi engellediği için JSONPlaceholder servisine geçtik
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testGetRequest() {
        // GET İsteği: Status Code, Response Body ve Süre Kontrolü
        given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200) // Status code kontrolü
                .time(lessThan(3000L)) // Süre kontrolü (İnternet hızına takılmamak için 3 sn yaptık)
                .body("name", equalTo("Ervin Howell")) // Response body içerisindeki değer kontrolü
                .log().all(); // Konsola yazdır
    }

    @Test
    public void testPostRequest() {
        // JSON Request Body
        String requestBody = "{\n" +
                "    \"title\": \"test otomasyon\",\n" +
                "    \"body\": \"basarili\",\n" +
                "    \"userId\": 1\n" +
                "}";

        // POST İsteği: Request Body, Status Code, Response Body ve Süre Kontrolü
        given()
                .contentType(ContentType.JSON)
                .body(requestBody) // Request body eklendi
                .when()
                .post("/posts")
                .then()
                .statusCode(201) // Status code 201 (Başarılı oluşturma)
                .time(lessThan(3000L)) // Süre kontrolü
                .body("title", equalTo("test otomasyon")) // Response body değer kontrolü
                .log().all(); // Konsola yazdır
    }
}
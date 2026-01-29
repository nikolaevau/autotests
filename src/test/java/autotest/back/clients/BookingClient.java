package autotest.back.clients;


import autotest.back.endpoints.ApiEndpoints;
import autotest.back.models.AuthRequest;
import autotest.back.models.BookingRequest;
import autotest.back.models.BookingResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import static io.restassured.RestAssured.given;

public class BookingClient {
    public String getAuthToken(String username, String password) {
        AuthRequest auth = new AuthRequest();
        auth.setUsername(username);
        auth.setPassword(password);

        return given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post(ApiEndpoints.BASE_URL + ApiEndpoints.AUTH)
                .then()
                .extract()
                .path("token");
    }

    // 2. Метод CreateBooking
    public BookingResponse createBooking(BookingRequest bookingRequest) {
        return given()
                .contentType(ContentType.JSON)
                .body(bookingRequest)
                .when()
                .post(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING)
                .then()
                .statusCode(200)
                .extract()
                .as(BookingResponse.class);
    }

    // 3. Метод GetBookings
    public Response getBookingIds() {
        return given()
                .when()
                .get(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING);
    }

    // 4. Метод GetBookingById
    public Response getBookingById(Integer id) {
        return given()
                .pathParam("id", id)
                .when()
                .get(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING_BY_ID);
    }

    // 5. Метод UpdateBooking
    public Response updateBooking(Integer id, BookingRequest bookingRequest, String token) {
        return given()
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .body(bookingRequest)
                .when()
                .put(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING_BY_ID);
    }

    // 6. Метод DeleteBooking
    public Response deleteBooking(Integer id, String token) {
        return given()
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .when()
                .delete(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING_BY_ID);
    }
}

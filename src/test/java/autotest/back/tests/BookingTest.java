package autotest.back.tests;

import autotest.back.clients.BookingClient;
import autotest.back.endpoints.ApiEndpoints;
import autotest.back.models.BookingDates;
import autotest.back.models.BookingRequest;
import autotest.back.models.BookingResponse;
import io.qameta.allure.*;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;

@Epic("API: Система бронирования")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookingTest {

    private static BookingClient client;
    private static String authToken;
    private static Integer createdBookingId;
    private static BookingRequest sampleBooking;

    @BeforeAll
    static void setUp() {
        client = new BookingClient();
        authToken = client.getAuthToken("admin", "password123");

        sampleBooking = new BookingRequest();
        sampleBooking.setFirstname("Ульяна");
        sampleBooking.setLastname("Николаева");
        sampleBooking.setTotalprice(3500);
        sampleBooking.setDepositpaid(true);

        BookingDates dates = new BookingDates();
        dates.setCheckin("2026-01-25");
        dates.setCheckout("2026-01-30");
        sampleBooking.setBookingdates(dates);

        sampleBooking.setAdditionalneeds("Завтрак");
    }

    @Test
    @Order(1)
    @DisplayName("1. Создание бронирования")
    @Description("Проверяем успешное создание бронирования")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Создание бронирования")
    void testCreateBooking() {
        Allure.step("Выполняем запрос на создание", () -> {
            BookingResponse response = client.createBooking(sampleBooking);
            createdBookingId = response.getBookingid();
        });

        Allure.step("Проверяем, что ID создан", () -> {
            assertThat("ID бронирования не должен быть null", createdBookingId != null);
        });
    }

    @Test
    @Order(2)
    @DisplayName("2. Негативный: Создание с пустым именем")
    @Description("Проверяем валидацию на пустое обязательное поле firstname")
    @Severity(SeverityLevel.NORMAL)
    @Story("Создание бронирования")
    void testCreateBookingWithEmptyFirstName() {
        Allure.step("Создаем бронирование с пустым именем", () -> {
            BookingRequest invalidBooking = new BookingRequest();
            invalidBooking.setFirstname("");
            invalidBooking.setLastname("Николаева");
            invalidBooking.setTotalprice(3500);
            invalidBooking.setDepositpaid(true);

            BookingDates dates = new BookingDates();
            dates.setCheckin("2026-01-25");
            dates.setCheckout("2026-01-30");
            invalidBooking.setBookingdates(dates);

            var response = given()
                    .contentType(ContentType.JSON)
                    .body(invalidBooking)
                    .when()
                    .post(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING);

            Allure.step("Проверяем, что сервер вернул ошибку", () -> {
                Assertions.assertNotEquals(200, response.statusCode(),
                        "При пустом имени должен быть код не 200");
            });
        });
    }

    @Test
    @Order(4)
    @DisplayName("3. Обновление бронирования")
    @Description("Проверяем успешное обновление данных бронирования")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Обновление бронирования")
    void testUpdateBooking() {
        Allure.step("Новые данные для обновления", () -> {
            // Создаем новые данные
            BookingRequest updateData = new BookingRequest();
            updateData.setFirstname("Ульяна");
            updateData.setLastname("Тройникова");
            updateData.setTotalprice(4500);
            updateData.setDepositpaid(false);

            // Копируем даты из старого
            BookingDates dates = new BookingDates();
            dates.setCheckin(sampleBooking.getBookingdates().getCheckin());
            dates.setCheckout(sampleBooking.getBookingdates().getCheckout());
            updateData.setBookingdates(dates);

            updateData.setAdditionalneeds("Полный пансион");

            Allure.step("Отправляем PUT запрос на обновление", () -> {
                var updateResponse = client.updateBooking(createdBookingId, updateData, authToken);
                Assertions.assertEquals(200, updateResponse.statusCode());
            });

            Allure.step("Проверяем, что данные изменились", () -> {
                var getResponse = client.getBookingById(createdBookingId);
                Assertions.assertEquals(200, getResponse.statusCode());

                // Проверяем отдельные поля
                Assertions.assertEquals("Тройникова", getResponse.jsonPath().getString("lastname"));
                Assertions.assertEquals(4500, getResponse.jsonPath().getInt("totalprice"));
            });
        });
    }
    @Test
    @Order(5)
    @DisplayName("4. Удаление бронирования")
    @Description("Проверяем успешное удаление бронирования")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Удаление бронирования")
    void testDeleteBooking() {
        Allure.step("Отправляем DELETE запрос", () -> {
            var deleteResponse = client.deleteBooking(createdBookingId, authToken);
            Assertions.assertEquals(201, deleteResponse.statusCode());
        });

        Allure.step("Проверяем, что бронирование удалено", () -> {
            var getResponse = client.getBookingById(createdBookingId);
            Assertions.assertEquals(404, getResponse.statusCode());
        });
    }

    @Test
    @Order(6)
    @DisplayName("5. Негативный: Удаление несуществующего ID")
    @Description("Проверяем обработку попытки удалить несуществующее бронирование")
    @Severity(SeverityLevel.NORMAL)
    @Story("Удаление бронирования")
    void testDeleteNonExistentBooking() {
        Allure.step("Пытаемся удалить бронирование с несуществующим ID", () -> {
            Integer nonExistentId = 999999;

            var response = given()
                    .header("Cookie", "token=" + authToken)
                    .pathParam("id", nonExistentId)
                    .when()
                    .delete(ApiEndpoints.BASE_URL + ApiEndpoints.BOOKING_BY_ID);

            Allure.step("Проверяем ответ", () -> {
                Assertions.assertNotEquals(200, response.statusCode(),
                        "При удалении несуществующего ID должен быть код не 200");
            });
        });
    }

    @Test
    @Order(3)
    @DisplayName("6. Получение списка бронирований")
    @Description("Проверяем, что созданное бронирование есть в общем списке")
    @Severity(SeverityLevel.NORMAL)
    @Story("Получение списка бронирований")
    void testGetBookings() {
        Allure.step("Получаем список всех ID", () -> {
            var response = client.getBookingIds();

            Allure.step("Проверяем статус код 200", () -> {
                Assertions.assertEquals(200, response.statusCode());
            });

            Allure.step("Проверяем, что список не пустой", () -> {
                var ids = response.jsonPath().getList("bookingid");
                Assertions.assertFalse(ids.isEmpty());
            });

            Allure.step("Проверяем, что наш ID есть в списке", () -> {
                var ids = response.jsonPath().getList("bookingid");
                Assertions.assertTrue(ids.contains(createdBookingId));
            });
        });
    }

}

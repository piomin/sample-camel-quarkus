package pl.piomin.samples.quarkus.serverless.order;

import com.github.piomin.entity.model.order.Order;
import com.github.piomin.entity.model.order.OrderStatus;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static io.restassured.RestAssured.given;
import static org.awaitility.Awaitility.await;

@QuarkusTest
public class OrderRouteTests {

    @Test
    void confirm() {
        Order o = new Order();
        o.setId(1L);
        o.setStatus(OrderStatus.IN_PROGRESS);

        // the order is created asynchronously by the timer route
        await().atMost(Duration.ofSeconds(15)).untilAsserted(() ->
                given().contentType(ContentType.JSON).body(o).post("/orders/confirm")
                        .then()
                        .statusCode(201));
    }
}

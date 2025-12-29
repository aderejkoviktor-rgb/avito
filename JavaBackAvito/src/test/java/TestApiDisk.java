import diskAPI.*;
import diskAPI.endPoints.EndPointsApi;

import org.junit.jupiter.api.*;
import java.util.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.core.IsEqual.equalTo;

public class TestApiDisk {


    @Test
    @DisplayName("Тест номер 1")
    void firstTest() throws InterruptedException {
        Methods.createPost("\n" +
                        "{\n" +
                        "        \"name\": \"1\",\n" +
                        "        \"price\": 2,\n" +
                        "        \"sellerId\": 3333333333,\n" +
                        "        \"statistics\": {\n" +
                        "            \"contacts\": 1,\n" +
                        "            \"likes\": 1,\n" +
                        "            \"viewCount\": 1\n" +
                        "        }\n" +
                        "        }")
                .statusCode(200);

        Methods.getPost("", Map.of())
                .statusCode(200);
        }
}
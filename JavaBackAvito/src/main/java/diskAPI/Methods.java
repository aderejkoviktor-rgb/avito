package diskAPI;

import diskAPI.endPoints.*;
import diskAPI.utils.*;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import java.util.*;
import static diskAPI.GeneralMethods.allMethod;

public class Methods extends Specs {

    @Step("Получение информации о содержимом корзины")
    public static ValidatableResponse getPost(String path, Map<String, String> pathParams) throws InterruptedException {
        pathParams = new HashMap<>(pathParams);
        pathParams.put("path", "/" + path);
        return allMethod("GET", EndPointsApi.getPost, pathParams);
    }

    @Step("Создаем файл")
    public static ValidatableResponse postFile(String path, String url, Map<String, String> pathParams) {
        pathParams = new HashMap<>(pathParams);
        pathParams.put("path", "/" + path);
        pathParams.put("url", url);
        return allMethod("POST", EndPointsApi.createPost, pathParams);
    }

}

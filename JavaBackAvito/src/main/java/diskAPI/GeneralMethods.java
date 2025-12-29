package diskAPI;

import diskAPI.endPoints.TimeOut;
import diskAPI.utils.Specs;
import io.restassured.response.ValidatableResponse;
import java.util.Map;

public class GeneralMethods {

    public static ValidatableResponse allMethod(String method, String endPoint, Map<String, String> pathParams) {
        ValidatableResponse response =
                Specs.requestSpecification().queryParams(pathParams).log().all()
                        .request(method, endPoint)
                        .then().log().all()
                        .assertThat();
        return response;
    }

}

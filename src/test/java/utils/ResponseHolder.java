package utils;

import io.restassured.response.Response;

public class ResponseHolder {
    private static Response lastResponse;

    public static void setLastResponse(Response response) {
        lastResponse = response;
    }

    public static Response getLastResponse() {
        return lastResponse;
    }

    public static void clear() {
        lastResponse = null;
    }
}

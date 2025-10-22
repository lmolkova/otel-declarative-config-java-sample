package org.example.app;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import java.io.IOException;
import io.opentelemetry.instrumentation.annotations.WithSpan;

public class App {
    private static final OkHttpClient client = new OkHttpClient();

    @WithSpan
    public static void main(String[] args) throws IOException {

        makeHttpCall("https://example.com", "GET");

        makeHttpCall("https://example.com", "OPTIONS");
    }

    private static Response makeHttpCall(String url, String method) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .method(method, null)
                .build();
        Response response = client.newCall(request).execute();
        System.out.println(method + " " + url + ", response code: " + response.code());
        return response;
    }
}

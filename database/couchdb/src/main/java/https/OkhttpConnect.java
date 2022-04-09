package https;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class OkhttpConnect {

    @Test
    public void helloWorld() {
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder().url("http://admin:123456@127.0.0.1:5984/albums/6e1295ed6c29495e54cc05947f18c8af").build();

        try {
            var response = client.newCall(request).execute();
            System.out.println(response.body().string());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        var app = new OkhttpConnect();
        app.helloWorld();
    }
}

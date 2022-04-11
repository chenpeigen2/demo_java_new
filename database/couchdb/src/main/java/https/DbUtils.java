package https;

import okhttp3.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DbUtils {

    public static String Cookie = "";
    private final static OkHttpClient client;

    private final static Map<String, String> m;

    private static volatile boolean authed = false;

    static {
        client = new OkHttpClient();
        m = new HashMap<>() {{
            put("Accept", "application/json");
            put("Content-Type", "application/json");
        }};
    }

    public static void auth() {
        RequestBody body = new FormBody.Builder()
                .add("name", "admin")
                .add("password", "123456").build();
        var r = new Request.Builder().url("http://localhost:5984/_session")
                .headers(Headers.of(m))
                .post(body).build();
        try {
            var res = client.newCall(r).execute();
            var cookie_list = res.headers().values("Set-Cookie");
            Cookie = cookie_list.get(0);
            authed = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void createDataBase(String db_name) {
        if (!authed) auth();
        m.put("Cookie", Cookie);
        Headers headers = Headers.of(m);
        var r = new Request.Builder().url("http://localhost:5984/albums").headers(headers).
                build();
        try {
            var res = client.newCall(r).execute();
            System.out.println(res.body().string());
        } catch (IOException e) {
            authed = false;
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        createDataBase("");
    }
}

package https;

import okhttp3.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DbUtils {

    public static String Cookie;

    private final static OkHttpClient client;

    private final static Map<String, String> m;

    private static volatile boolean authed = false;

    private static final String HOST = "http://localhost:5984/";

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
        var r = new Request.Builder().url(HOST + "_session")
                .headers(Headers.of(m))
                .method("POST", body)
                .build();
        try {
            var res = client.newCall(r).execute();
            var cookie_list = res.headers().values("Set-Cookie");
            Cookie = cookie_list.get(0);
            authed = true;
            m.put("Cookie", Cookie);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void createDataBase(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        RequestBody body = new FormBody.Builder().build();
        var r = new Request.Builder().url(HOST + db_name).headers(headers)
                .method("PUT", body)
                .build();
        try {
            var res = client.newCall(r).execute();
            System.out.println(res.body().string());
        } catch (IOException e) {
            authed = false;
            e.printStackTrace();
        }
    }

    public static void getDataBaseInfo(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        var r = new Request.Builder().url(HOST + db_name).headers(headers).build();
        try {
            var res = client.newCall(r).execute();
            System.out.println(res.body().string());
        } catch (IOException e) {
            authed = false;
            e.printStackTrace();
        }
    }

    public static void deleteDataBase(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        var r = new Request.Builder().url(HOST + db_name).headers(headers)
                .delete()
                .build();
        try {
            var res = client.newCall(r).execute();
            System.out.println(res.body().string());
        } catch (IOException e) {
            authed = false;
            e.printStackTrace();
        }
    }

    public static void insertDocumentToDataBase(String db_name) {
        if (!authed) auth();
        var header = Headers.of(m);

        var body = RequestBody.create("""
                {
                    "servings": 4,
                    "subtitle": "Delicious with fresh bread",
                    "title": "Fish Stew"
                }
                """, MediaType.get("application/json"));


        var r = new Request.Builder().url(HOST + db_name).headers(header)
                .method("POST", body)
                .build();


        try {
            var res = client.newCall(r).execute();

            System.out.println(res.body().string());

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
//        createDataBase("helloworld");
//        getDataBaseInfo("helloworld");
        insertDocumentToDataBase("helloworld");
//        deleteDataBase("helloworld");
//        getDataBaseInfo("albums");
    }
}

package utils;

import lombok.SneakyThrows;
import okhttp3.*;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.File;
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

    /**
     * auth
     */
    @SneakyThrows
    public static void auth() {
        RequestBody body = new FormBody.Builder()
                .add("name", "admin")
                .add("password", "123456").build();
        var r = new Request.Builder().url(HOST + "_session")
                .headers(Headers.of(m))
                .method("POST", body)
                .build();

        var res = client.newCall(r).execute();
        var cookie_list = res.headers().values("Set-Cookie");
        Cookie = cookie_list.get(0);
        authed = true;
        m.put("Cookie", Cookie);
    }

    @SneakyThrows
    public static void createDb(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        RequestBody body = new FormBody.Builder().build();
        var r = new Request.Builder().url(HOST + db_name).headers(headers)
                .method("PUT", body)
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    @SneakyThrows
    public static void getDbInfo(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        var r = new Request.Builder().url(HOST + db_name).headers(headers).build();

        client.newCall(r).enqueue(new Callback() {
            @Override
            public void onFailure(@NotNull Call call, @NotNull IOException e) {

            }

            @Override
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                var res = client.newCall(r).execute();
                System.out.println(res.body().string());
            }
        });

    }

    @SneakyThrows
    public static void deleteDb(String db_name) {
        if (!authed) auth();
        var headers = Headers.of(m);
        var r = new Request.Builder().url(HOST + db_name).headers(headers)
                .delete()
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());

    }

    @SneakyThrows
    public static <T> void addDoc(String db_name, T data) {
        if (!authed) auth();
        var header = Headers.of(m);

        RequestBody body = null;

        if (data instanceof String s) {
            body = RequestBody.create(s, MediaType.get("application/json"));
        }

        if (data instanceof File f) {
            body = RequestBody.create(f, MediaType.get("application/json"));
        }

        if (body == null) throw new IllegalArgumentException("Type error");

        var r = new Request.Builder().url(HOST + db_name).headers(header)
                .method("POST", body)
                .build();


        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    @SneakyThrows
    public static void findAllDocs(String db_name) {
        if (!authed) auth();
        var header = Headers.of(m);

        var r = new Request.Builder().url(HOST + db_name + "/_all_docs").headers(header)
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    @SneakyThrows
    public static void findAllDocs(String db_name, String condition) {
        if (!authed) auth();
        var header = Headers.of(m);

        var body = RequestBody.create(condition, MediaType.get("application/json"));

        var r = new Request.Builder().url(HOST + db_name + "/_all_docs").headers(header)
                .method("POST", body)
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());

    }

    @SneakyThrows
    public static void filterDocs(String db_name, String filter) {
        if (!authed) auth();
        var header = Headers.of(m);
        var body = RequestBody.create(filter, MediaType.get("application/json"));
        var r = new Request.Builder().url(HOST + db_name + "/_find").headers(header)
                .method("POST", body)
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    /**
     * @param db_name db-name we are about to use to create the idx
     */
    public static void createIndex(String db_name) {
        var info = """
                {"index": {"fields": ["servings"]}, "name": "servings-index", "type": "json"}
                """;
        createIndex(db_name, info);
    }

    @SneakyThrows
    public static void createIndex(String db_name, String info) {
        if (!authed) auth();
        var header = Headers.of(m);
        var body = RequestBody.create("""
                {"index": {"fields": ["servings"]}, "name": "servings-index", "type": "json"}
                """, MediaType.get("application/json"));
        var r = new Request.Builder().url(HOST + db_name + "/_index").headers(header)
                .method("POST", body)
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    @SneakyThrows
    public static void findSpecDoc(String db_name, String docId) {
        if (!authed) auth();
        var header = Headers.of(m);
        var r = new Request.Builder().url(HOST + db_name + "/" + docId).headers(header)
                .get()
                .build();

        var res = client.newCall(r).execute();
        System.out.println(res.body().string());
    }

    public static void main(String[] args) {
        getDbInfo("helloworld");
    }
}

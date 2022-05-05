package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.SneakyThrows;
import utils.models.Host;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class JsonUtils {

    public final static Gson gson;
    public final static Type mType;

    public static List<Host> hosts;

    static {
        gson = new Gson();
        mType = new TypeToken<Map<String, String>>() {
        }.getType();
    }

    @SneakyThrows
    public static List<Host> readProps() {
        if (hosts == null) {
            hosts = gson.fromJson(new FileReader(Objects.requireNonNull(JsonUtils.class.getClassLoader().getResource("sids.json")).getFile()), new TypeToken<List<Host>>() {
            }.getType());
        }
        return hosts;
    }

    public static List<String> sids() {
        var hosts = readProps();
        List<String> ans = new ArrayList<>();
        for (var h : hosts) {
            ans.add(h.getSid());
        }
        return ans;
    }

    private static String DEFAULT_HOST = "127.0.0.1";
    private static int DEFAULT_PORT = 5984;

    public static String getHost(String sid) {
        var hosts = readProps();
        for (var h : hosts
        ) {
            if (sid.equals(h.getSid())) {
                return h.getHost();
            }
        }
        return DEFAULT_HOST;
    }

    public static int getPort(String sid) {
        var hosts = readProps();
        for (var h : hosts
        ) {
            if (sid.equals(h.getSid())) {
                return h.getPort();
            }
        }
        return DEFAULT_PORT;
    }

    public static void main(String[] args) {
        var l = readProps();
        System.out.println(l);
    }
}

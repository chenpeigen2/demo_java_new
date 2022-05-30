package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import config.model.Host;
import lombok.Getter;
import lombok.SneakyThrows;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class JsonUtils {

    private JsonUtils() {

    }

    @Getter
    private final static Gson gson;

    @Getter
    private final static Type mType;

    private static volatile List<Host> hosts;

    static {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        mType = new TypeToken<Map<String, String>>() {
        }.getType();
    }

    @SneakyThrows
    public synchronized static List<Host> readProps() {
        if (hosts == null) {
            hosts = gson.fromJson(new FileReader("/home/mi/demo_java/bc/algorithm/src/main/resources/localsid.json"), new TypeToken<List<Host>>() {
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

    private static final String DEFAULT_HOST = "127.0.0.1";
    private static final int DEFAULT_PORT = 5984;

    public static String getHost(String sid) {
        var hosts = readProps();
        for (var h : hosts) {
            if (sid.equals(h.getSid())) {
                return h.getHost();
            }
        }
        return DEFAULT_HOST;
    }

    public static int getPort(String sid) {
        var hosts = readProps();
        for (var h : hosts) {
            if (sid.equals(h.getSid())) {
                return h.getPort();
            }
        }
        return DEFAULT_PORT;
    }

    public static Host host(String sid) {
        var hosts = readProps();
        for (var h : hosts) {
            if (sid.equals(h.getSid())) {
                return h;
            }
        }
        return null;
    }
}

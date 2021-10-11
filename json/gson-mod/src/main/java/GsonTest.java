import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

public class GsonTest {


    static String s = """
                {
                    "code" : 1,
                    "msg" : "success",
                    "data" : {
                        "age" : 12,
                        "name" : "fpx"
                    }
                }
            """;

    public static void main(String[] args) {


        Gson g = new Gson();
        Map<String, Object> m = g.fromJson(s, HashMap.class);


        for (Map.Entry<String, Object> entry : m.entrySet()) {
            System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
        }
    }
}

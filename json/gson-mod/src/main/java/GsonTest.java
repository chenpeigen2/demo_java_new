import com.google.gson.Gson;
import com.google.gson.JsonParser;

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


        var obj = JsonParser.parseString(s).getAsJsonObject();

        var obj2 = obj.getAsJsonObject("data");


        for (var entry : obj2.entrySet()) {
            System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
        }
    }
}

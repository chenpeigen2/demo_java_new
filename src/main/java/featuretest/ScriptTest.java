package featuretest;

import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class ScriptTest {
    //    https://blog.csdn.net/hqwang4/article/details/78777716
    static ScriptEngineManager factory = new ScriptEngineManager();

    static void a1() {
        // create a JavaScript engine
        ScriptEngine engine = factory.getEngineByName(
                "JavaScript"
        );
        engine.put("a", 4);
        engine.put("b", 6);

        try {
            Object maxNum = engine.eval(
                    "function max_num(a,b){return (a>b)?a:b;}max_num(a,b);"
            );

            System.out.println("max_num:" + maxNum);
        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    static void a2() {
        ScriptEngineManager factory =
                new
                        ScriptEngineManager();

        // create a JavaScript engine


        ScriptEngine engine = factory.getEngineByName(
                "JavaScript"
        );

        try {
            engine.eval(
                    "function max_num(a,b){return (a>b)?a:b;}"
            );
            Invocable invoke = (Invocable) engine;

            Object maxNum = invoke.invokeFunction(
                    "max_num"
                    ,
                    4
                    ,
                    6
            );
            System.out.println(maxNum);
            maxNum = invoke.invokeFunction(
                    "max_num"
                    ,
                    7
                    ,
                    6
            );
            System.out.println(maxNum);
        } catch
        (Exception e) {
            // TODO: handle exception
        }
    }

    public static void main(String[] args) throws ScriptException {

        a1();

        ScriptEngineManager engineManager = new ScriptEngineManager();
        ScriptEngine engine = engineManager.getEngineByName("js");
        engine.eval("print('Hello Js!')");

        a2();
    }
}

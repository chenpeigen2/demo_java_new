package featuretest.functions;

import java.util.function.Consumer;

public class Core {
    public static void main(String[] args) {
        Consumer<String> nameConsumer = s -> {
            System.out.println(s);
        };

        nameConsumer.accept("sdfsadfsadf");

        nameConsumer.accept("hello world");
    }
}

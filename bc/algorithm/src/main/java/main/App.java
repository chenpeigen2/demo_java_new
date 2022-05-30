package main;

import config.Config;

public class App {
    private final static Config config = new Config(0.8f, 1000, 10, 8);

    public static void main(String[] args) {
        MultiQuery multiRetry = new MultiQuery();
        String condition = "a"; // the condition we are using , and now is couchdb
        multiRetry.queryWithTry(config, condition);
    }

}

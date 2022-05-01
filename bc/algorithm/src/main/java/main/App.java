package main;

import config.Config;

public class App {
    private final static Config config;

    static {
        config = new Config();
        initConfig();
    }

    private static void initConfig() {
        config.setThreshold(0.8f);
        config.setTime_interval(1000);
    }

    public static void main(String[] args) {
        MultiQuery multiRetry = new MultiQuery();
        String condition = "a"; // the condition we are using , and now is couchdb
        var ans = multiRetry.query(config, condition);
        System.out.println(ans);
    }

}

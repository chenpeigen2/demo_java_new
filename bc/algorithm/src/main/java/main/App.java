package main;

import config.Config;
import query.Partition;

import java.util.concurrent.Executor;

public class App {

    public static void main(String[] args) {
        Config config = new Config();
        // we only should set the three elements
        config.setSID(1);
        config.setThreshold(0.8f);
        config.setTime_interval(1000);
        var app = new Partition(config);
        var ans = app.domMethod();
        System.out.println(ans);
    }

}

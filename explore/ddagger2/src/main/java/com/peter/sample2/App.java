package com.peter.sample2;

public class App {
    public static void main(String[] args) {
        final var zainan1 = DaggerWaimaiPingTai.builder().build().waimai();
        System.out.println(zainan1.eat());
    }
}

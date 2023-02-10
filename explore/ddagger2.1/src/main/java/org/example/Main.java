package org.example;

import javax.inject.Inject;

public class Main {

    public static void main(String[] args) {
        final ZhaiNan zhaiNan = DaggerComponent.builder().build().waimai();
        System.out.println(zhaiNan.iNoodle1);
    }
}
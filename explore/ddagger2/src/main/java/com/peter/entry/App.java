package com.peter.entry;

import com.peter.sample1.DaggerPlatform;
import com.peter.sample1.ZhaiNan;

public class App {
    public static void main(String[] args) {
        final ZhaiNan zainan = DaggerPlatform.builder()
                .build()
                .waimai();
    }
}

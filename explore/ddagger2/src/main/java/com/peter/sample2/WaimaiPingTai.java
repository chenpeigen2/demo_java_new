package com.peter.sample2;

import com.peter.sample1.ZhaiNan;
import dagger.Component;

@Component(modules = ShangjiaAModule.class)
public interface WaimaiPingTai {
    ZhaiNan waimai();
}


package com.peter.sample2;

import com.peter.sample1.ZhaiNan;
import com.peter.sample3.Activity;
import com.peter.sample3.PageScope;
import dagger.Component;

import javax.inject.Singleton;

@PageScope
@Component(modules = ShangjiaAModule.class)
public interface WaimaiPingTai {
    ZhaiNan waimai();

    /**
     * inject it itself
     **/
    void inject(Activity mActivity);
}


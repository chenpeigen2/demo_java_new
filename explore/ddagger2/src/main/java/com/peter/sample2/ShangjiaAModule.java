package com.peter.sample2;

import com.peter.sample1.Baozi;
import com.peter.sample1.Noodle;
import dagger.Module;
import dagger.Provides;

@Module
public class ShangjiaAModule {

    @Provides
    public Baozi provideBaozi() {
        return new Baozi("豆沙包");
    }

    @Provides
    public Noodle provideNoodle() {
        return new Noodle();
    }
}

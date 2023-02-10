package org.example;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;

@Module
//@Module(includes = ShangjiaAModule.AbsModule.class)
public abstract class ShangjiaAModule {
    @Provides
    public static Baozi1 provideBaozi() {
        return new Baozi1();
    }

//    @Module
//    interface AbsModule {
        @Binds
        abstract INoodle1 provodesNoodle(Noodle11 noodle1);
//    }

}

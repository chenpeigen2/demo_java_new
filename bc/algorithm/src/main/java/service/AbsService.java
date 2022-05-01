package service;

import config.Config;
import lombok.Getter;
import lombok.Setter;

public abstract class AbsService implements Service {

    /**
     * config support for the future
     */
    protected final Config config;

    /**
     * service id that represents the service
     */
    @Getter
    @Setter
    private String sid;

    public AbsService(String sid, Config config) {
        this.sid = sid;
        this.config = config;
    }
}

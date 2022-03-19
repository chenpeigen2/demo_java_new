package query;

import lombok.Getter;

public class Partition {

    @Getter
    private Config config;

    @Getter
    private Query query;

    public Partition(Config config) {
        if (config == null) throw new IllegalArgumentException("config must apply");
        this.config = config;
    }

    /**
     * the core method
     */
    public void domMethod() {
        // init the query and the service
        query = new Query();
        query.setConfig(config);
        // init the service and make the config set the service (opt)
        query.loadService();

    }
}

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
        query = new Query();
    }
}

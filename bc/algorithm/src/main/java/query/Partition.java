package query;

import config.Config;
import lombok.Getter;
import lombok.NonNull;

public class Partition {

    private String[] ids;

    @Getter
    @NonNull
    private final Config config;

    @Getter
    private Query query;

    public Partition(@NonNull Config config) {
        this.config = config;
    }

    /**
     * the core method
     */
    public void domMethod() {
        // init the query
        query = new Query(config);
        // init the service and make the config set the service (opt)
        query.loadService();
        // we find all the ids
        if (ids == null) ids = query.ids();
        // then we need to
    }
}

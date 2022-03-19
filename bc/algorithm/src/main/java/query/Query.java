package query;

import entity.Node;
import service.Service;
import service.ServiceHelper;

import java.util.ArrayList;
import java.util.List;

public class Query {
    /**
     * the config
     */
    private final Config config;

    /**
     * the service
     */
    private final Service service;

    /**
     * constructor the Query
     */
    public Query() {
        config = new Config();
        config.config(0);
        service = ServiceHelper.getService(config.getSID());
    }

    /**
     * @param keys the given query keys
     * @return we find all the data,and prepare the partition
     */
    List<Node> queries(List<String> keys) {
        List<Node> query = new ArrayList<>();
        keys.forEach(key -> {
            Node node = service.query(key);
            query.add(node);
        });
        return query;
    }
}

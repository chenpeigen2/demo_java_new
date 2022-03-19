package query;

import entity.Node;
import service.Service;
import service.ServiceHelper;

import java.util.ArrayList;
import java.util.List;

public class Query {

    private final Service service;

    public Query() {
        service = ServiceHelper.getService(0);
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

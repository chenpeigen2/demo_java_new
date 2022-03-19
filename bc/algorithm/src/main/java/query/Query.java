package query;

import entity.Node;
import lombok.Getter;
import lombok.Setter;
import service.Service;
import service.ServiceHelper;
import service.ServiceType;
import service.SimpleService;

import java.util.ArrayList;
import java.util.List;

public class Query {
    /**
     * the config
     */
    @Getter
    @Setter
    private Config config;

    /**
     * the service
     */
    private Service service;

    /**
     * @param keys the given query keys
     * @return we find all the data,and prepare the partition
     */
    List<Node> queries(List<String> keys) {
        // fist it should load the service
        loadService();

        List<Node> query = new ArrayList<>();
        keys.forEach(key -> {
            Node node = service.query(key);
            query.add(node);
        });

        return query;
    }

    /**
     * load the service we are calling
     */
    void loadService() {
        if (!checkNullable()) return;
        service = ServiceHelper.getService(config.getSID(), ServiceType.DEFAULT);
        config.setService(service);
    }

    /**
     * @return true if the service ,false service is not null
     */
    boolean checkNullable() {
        if (config == null) throw new IllegalArgumentException("please config");
        return service == null;
    }
}

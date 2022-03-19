package query;

import config.Config;
import entity.Node;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import service.Service;
import service.ServiceHelper;
import service.ServiceType;

import java.util.ArrayList;
import java.util.List;

public class Query {
    /**
     * the config
     */
    @NonNull
    @Getter
    private Config config;

    /**
     * the service
     */
    @Getter
    private Service service;

    public Query(@NonNull Config config) {
        this.config = config;
    }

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
     * @return key ids the node we are monitoring
     */
    public String[] ids() {
        // fist it should load the service
        loadService();
        return service.ids();
    }

    /**
     * load the service we are calling
     */
    public void loadService() {
        if (!isNull()) return;
        service = ServiceHelper.getService(config.getSID(), ServiceType.DEFAULT);
        config.setService(service);
    }

    /**
     * @return true if the service ,false service is not null
     */
    private boolean isNull() {
        if (config == null) throw new IllegalArgumentException("please config");
        return service == null;
    }
}

package query;

import config.Config;
import entity.Node;
import lombok.Getter;
import lombok.NonNull;
import lombok.SneakyThrows;
import service.AbsService;
import service.Service;
import service.ServiceHelper;
import service.ServiceType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Query implements Serviceable, Queryable {
    /**
     * the config
     */
    @NonNull
    @Getter
    private final Config config;
    /**
     * the service
     */
    private static final ThreadLocal<Service> service;

    static {
        service = new ThreadLocal<>();
    }

    public Query(@NonNull Config config) {
        this.config = config;
    }

    /**
     * temporary define the thread counts
     */
    private static final int DEFAULT_LEN = 12;

    /**
     * @param condition condition the query use
     * @return we find all the data,and prepare the partition
     */
    @Override
    @SneakyThrows
    public List<Node> query(String condition, List<String> sids) {
        ExecutorService pool = Executors.newFixedThreadPool(DEFAULT_LEN);
        List<Node> query = new ArrayList<>();
        final CountDownLatch latch = new CountDownLatch(sids.size());
        sids.forEach(sid -> pool.submit(() -> {
            loadService(sid);
            Node node = service.get().query(condition);
            if (node != null) {
                query.add(node);
            }
            latch.countDown();
        }));
        latch.await();
        System.out.println(query);
        if (!pool.isShutdown()) pool.shutdown();
        return query;
    }

    /**
     * load the service we are calling
     */
    public void loadService(String sid) {
        if (!isNull() || checkSid(sid)) return;
        service.set(createService(sid));
    }

    /**
     * @return true if the service ,false service is not null
     */
    private boolean isNull() {
        return service.get() == null;
    }

    /**
     * @param sid service id
     * @return if thread hold the same return true,else false
     */
    private boolean checkSid(String sid) {
        AbsService s = (AbsService) service.get();
        return s.getSid().equals(sid);
    }

    @Override
    public Service createService(String sid) {
        return ServiceHelper.createService(sid, ServiceType.TYPE_COUCHDB, config);
    }
}

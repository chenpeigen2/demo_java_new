package query;

import config.Config;
import entity.Node;
import lombok.NonNull;
import lombok.SneakyThrows;
import service.AbsService;
import service.Service;
import service.ServiceHelper;
import service.ServiceType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @param config the config
 */
public record Query(@NonNull Config config) implements Serviceable, Queryable {
    /**
     * the service
     */
    private static final ThreadLocal<Service> service;

    static {
        service = new ThreadLocal<>();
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
        List<Node> query = new CopyOnWriteArrayList<>();
        executeSync(query, condition, sids);
        return query;
    }

    private void executeSync(List<Node> query, String condition, List<String> sids) {
        for (String sid : sids) {
            Node n = createService(sid).query(condition);
            System.out.println(n);
            query.add(n);
        }
    }

    @SneakyThrows
    private void executeAsync(List<Node> query, String condition, List<String> sids) {
        ExecutorService pool = Executors.newFixedThreadPool(DEFAULT_LEN);
        final CountDownLatch latch = new CountDownLatch(sids.size());
        sids.forEach(sid -> pool.submit(() -> {
            loadService(sid);
            Node node = service.get().query(condition);
            System.out.println(sid + "<<<<<<<<<<< >>>>>>>>>>");
            System.out.println(node);
            System.out.println(sid + ">>>>>>>>>>> <<<<<<<<<<");
            if (node != null) {
                query.add(node);
            }
            latch.countDown();
        }));
        latch.await();
        if (!pool.isShutdown()) pool.shutdown();
    }


    /**
     * load the service we are calling
     */
    public synchronized void loadService(String sid) {
        if (!isNull() && checkSid(sid)) return;
        service.set(createService(sid));
    }

    /**
     * @return true if the service ,false service is not null
     */
    private synchronized boolean isNull() {
        return service.get() == null;
    }

    /**
     * @param sid service id
     * @return if thread hold the same return true,else false
     */
    private boolean checkSid(String sid) {
        if (service.get() == null) return false;
        AbsService s = (AbsService) service.get();
        return s.getSid().equals(sid);
    }

    @Override
    public Service createService(String sid) {
        return ServiceHelper.createService(sid, ServiceType.TYPE_COUCHDB);
    }
}

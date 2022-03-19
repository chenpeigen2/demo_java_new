package service;

public class ServiceHelper {
    private static Service service;

    public static Service getService(int sid) {
        if (service == null) createService(sid);
        return service;
    }

    private static void createService(int sid) {
        if (sid == -1) throw new IllegalArgumentException("wrong sid");
        service = new SimpleService(sid);
    }
}

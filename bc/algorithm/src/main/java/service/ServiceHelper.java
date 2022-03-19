package service;

/**
 * class for acess the service
 */
public class ServiceHelper {
    private static Service service;

    public static Service getService(int sid, ServiceType type) {
        if (service == null) createService(sid, type);
        return service;
    }

    private static void createService(int sid, ServiceType type) {
        if (sid == -1) throw new IllegalArgumentException("wrong sid");
        switch (type) {
            case DEFAULT -> service = new SimpleService(sid);
            case TYPE_1 -> System.out.println("TYPE_1");
            case TYPE_2 -> System.out.println("TYPE_2");
            default -> System.out.println("default");
        }
    }
}

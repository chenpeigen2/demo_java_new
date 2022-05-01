package service;

import config.Config;
import lombok.NonNull;

/**
 * class for access the service
 */
public class ServiceHelper {

    /**
     * create a service that a man can hold
     */
    public static Service createService(String sid, @NonNull ServiceType type, Config config) {
        switch (type) {
            case TYPE_COUCHDB -> {
                return new CouchService(sid, config);
            }
            case TYPE_MYSQL -> System.out.println("TYPE_MYSQL");
            default -> System.out.println("default");
        }
        return null;
    }
}

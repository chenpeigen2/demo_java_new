package service.extension.couchdb;

/**
 * class mapping sid to the spec service
 */
public class CouchDbServiceHolder {
    public final String host(String sid) {
        if (sid.equals("a")) {
            return "127.0.0.1";
        } else if (sid.equals("b")) {
            return "127.0.0.1";
        } else if (sid.equals("c")) {
            return "127.0.0.1";
        }
        return "127.0.0.1";
    }

    public final int port(String sid) {
        if (sid.equals("a")) {
            return 5984;
        } else if (sid.equals("b")) {
            return 5984;
        } else if (sid.equals("c")) {
            return 5984;
        }
        return 5984;
    }
}

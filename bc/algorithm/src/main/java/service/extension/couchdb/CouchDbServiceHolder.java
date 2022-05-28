package service.extension.couchdb;

import utils.JsonUtils;

/**
 * class mapping sid to the spec service
 */
public final class CouchDbServiceHolder {
    public static String host(String sid) {
        return JsonUtils.getHost(sid);
    }

    public static int port(String sid) {
        return JsonUtils.getPort(sid);
    }
}

package service.extension.couchdb;

import utils.JsonUtils;

/**
 * class mapping sid to the spec service
 */
public class CouchDbServiceHolder {
    public final String host(String sid) {
        return JsonUtils.getHost(sid);
    }

    public final int port(String sid) {
        return JsonUtils.getPort(sid);
    }
}

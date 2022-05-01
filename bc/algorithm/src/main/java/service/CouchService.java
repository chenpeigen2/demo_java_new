package service;

import config.Config;
import entity.Node;
import service.extension.couchdb.CouchDbExtension;
import service.extension.couchdb.CouchDbServiceHolder;

public class CouchService extends AbsService {

    private final CouchDbExtension dbExtension;

    public CouchService(String sid, Config config) {
        super(sid, config);
        CouchDbServiceHolder holder = new CouchDbServiceHolder();
        dbExtension = new CouchDbExtension(config, holder.host(getSid()), holder.port(sid));
    }

    @Override
    public Node query(String condition) {
        return dbExtension.query(condition);
    }
}

package service;

import config.Config;
import entity.Node;
import service.extension.ServiceHolder;
import service.extension.couchdb.CouchDbExtension;
import service.extension.couchdb.CouchDbServiceHolder;

public class CouchService extends AbsService {

    private final CouchDbExtension dbExtension;

    public CouchService(String sid, Config config) {
        super(sid, config);
        CouchDbServiceHolder serviceHolder = (CouchDbServiceHolder) map();
        dbExtension = new CouchDbExtension(config, serviceHolder.host(getSid()));
    }

    @Override
    public Node query(String condition) {
        return dbExtension.query(condition);
    }

    @Override
    public ServiceHolder map() {
        return new CouchDbServiceHolder(getSid());
    }
}

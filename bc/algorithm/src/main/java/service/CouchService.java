package service;

import entity.Node;
import service.extension.couchdb.CouchDbExtension;
import service.extension.couchdb.CouchDbServiceHolder;

public class CouchService extends AbsService {

    private final CouchDbExtension dbExtension;

    public CouchService(String sid) {
        super(sid);
        CouchDbServiceHolder holder = new CouchDbServiceHolder();
        dbExtension = new CouchDbExtension(holder.host(getSid()), holder.port(sid));
    }

    /**
     * @param condition query-condition
     * @return the query answer
     */
    @Override
    public Node query(String condition) {
        return dbExtension.query(condition);
    }
}

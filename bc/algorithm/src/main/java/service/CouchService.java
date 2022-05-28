package service;

import entity.Node;
import service.extension.couchdb.CouchDbExtension;
import service.extension.couchdb.CouchDbServiceHolder;

public class CouchService extends AbsService {

    private final CouchDbExtension dbExtension;

    public CouchService(String sid) {
        super(sid);
        dbExtension = new CouchDbExtension(CouchDbServiceHolder.host(getSid()), CouchDbServiceHolder.port(sid));
    }

    /**
     * for simple query only
     *
     * @param condition query-condition
     * @return the query answer
     */
    @Override
    public Node query(String condition) {
        return dbExtension.query(condition);
    }

    @Override
    public Node query(String condition, String db_name) {
        return dbExtension.query(condition, db_name);
    }
}

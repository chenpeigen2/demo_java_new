package service;

import entity.Node;
import service.extension.CouchDbExtension;
import utils.DbUtils;

public class CouchService extends AbsService {

    CouchDbExtension dbExtension = new CouchDbExtension();

    public CouchService(int sid) {
        super(sid);
    }

    @Override
    public Node query(String key) {
        // TODO
        dbExtension.findAllFilterDoc();
        return null;
    }

    @Override
    public String[] ids() {
        // TODO
//        dbUtils.findAllDocs(null, null);
        return new String[0];
    }
}

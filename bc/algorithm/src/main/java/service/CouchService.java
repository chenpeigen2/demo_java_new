package service;

import config.Config;
import entity.Node;
import service.extension.CouchDbExtension;
import utils.DbUtils;

public class CouchService extends AbsService {

    private final CouchDbExtension dbExtension;

    public CouchService(int sid, Config config) {
        super(sid, config);
        dbExtension = new CouchDbExtension(config);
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

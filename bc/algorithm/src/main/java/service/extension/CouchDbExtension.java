package service.extension;

import config.Config;
import utils.DbUtils;

/**
 * extension for couch db , for add a default
 * if you are watch this ,it's better for u to make a file like this
 */
public class CouchDbExtension {

    private final Config config;

    private final DbUtils dbUtils;

    public CouchDbExtension(Config config) {
        this.config = config;
        dbUtils = new DbUtils(config);
    }

    public void createDb() {

    }

    /**
     * find doc with the filter condition (case find all docs is useless for the case)
     */
    public void findAllFilterDoc() {

    }


    /**
     * add bulk docs in one http
     */
    public void addDocs() {

    }

    /**
     * add single-doc in one http
     */
    public void addDoc() {

    }

    public void findSpecDoc() {

    }

    public void filterFind() {

    }
}

package service.extension;

import config.Config;
import utils.DbUtils;

import java.io.IOException;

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

    /**
     * {
     * "ok": true
     * }
     */
    public void createDb() {
        var res = dbUtils.createDb("cars");
        if (res.body() != null) {
            try {
                System.out.println(res.body().string());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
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

        var data = """
                """;

        dbUtils.addBulkDoc("cars", data);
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

    public static void main(String[] args) {
        CouchDbExtension couchDbExtension = new CouchDbExtension(null);
        couchDbExtension.createDb();
    }
}

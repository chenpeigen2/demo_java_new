package service.extension;

import com.google.gson.Gson;
import config.Config;
import entity.Node;
import org.apache.commons.io.FileUtils;
import utils.DbUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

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
        try (var res = dbUtils.createDb("cars")) {
            if (res.body() != null) {
                try {
                    System.out.println(res.body().string());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /**
     * find doc with the filter condition (case find all docs is useless for the case)
     */
    public void findAllFilterDoc() {

    }

    public void filterFind() {

    }


    /**
     * add bulk docs in one http
     */
    public void addDocs() {

        String data = null;
        try {
            String all = Objects.requireNonNull(this.getClass().getClassLoader().getResource("all.json")).getFile();
            data = FileUtils.readFileToString(new File(all), "utf-8");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (data != null) {
            try (var res = dbUtils.addBulkDoc("cars", data)) {
                if (res.body() != null) {
                    try {
                        System.out.println(res.body().string());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }

    /**
     * add single-doc in one http
     */
    public void addDoc() {

    }

    public void findSpecDoc(String docId) {
        try (var res = dbUtils.findSpecDoc("cars", docId)) {
            if (res.body() != null) {
                try {
                    System.out.println(res.body().string());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


    public static void main(String[] args) {
        CouchDbExtension couchDbExtension = new CouchDbExtension(null);
//        couchDbExtension.createDb();
//        couchDbExtension.addDocs();

//        couchDbExtension.findSpecDoc("a");

        try (var res = couchDbExtension.dbUtils.uuids(5)) {
            if (res.body() != null) {
                try {
                    System.out.println(res.body().string());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        }

    }
}

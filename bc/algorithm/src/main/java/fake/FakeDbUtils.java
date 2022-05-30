package fake;

import config.model.Host;
import lombok.SneakyThrows;
import utils.DbUtils;
import utils.JsonUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.logging.Logger;

import static utils.DbUtils.checkDbUtils;

public final class FakeDbUtils {


    private static final Logger logger = Logger.getLogger("FakeDbUtils");


    /**
     * create database named fake
     */
    public void createFakeDb(Host host) {
        DbUtils dbUtils = checkDbUtils(host);
        dbUtils.setHOST(host.getHost());
        dbUtils.setPORT(host.getPort());
        var res = dbUtils.createDb("fake");
        try {
            assert res.body() != null;
            logger.info("host at : " + host);
            logger.info(res.body().string());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        res.close();
    }

    public void createFakeDb() {
        JsonUtils.readProps().forEach(this::createFakeDb);
    }

    public void deleteFakeDb() {
        JsonUtils.readProps().forEach(this::deleteFakeDb);
    }

    /**
     * delete the fake database named fake
     */
    public void deleteFakeDb(Host host) {
        DbUtils dbUtils = checkDbUtils(host);
        var res = dbUtils.deleteDb("fake");
        try {
            assert res.body() != null;
            logger.info("host at : " + host);
            logger.info(res.body().string());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        res.close();
    }

    public void addFakeData() {
        List<String> fakeData = generateFakeData();
        List<Host> hosts = JsonUtils.readProps();
        for (int i = 0; i < fakeData.size(); i++) {
            addFakeData(hosts.get(i), fakeData.get(i));
        }
    }

    public void addFakeData(Host host, String data) {
        DbUtils dbUtils = checkDbUtils(host);
        var res = dbUtils.addDoc("fake", data);
        try {
            assert res.body() != null;
            logger.info("HOST :" + host);
            logger.info("data :" + data);
            logger.info(res.body().string());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        res.close();
    }

    public List<String> generateFakeData() {
        var l = JsonUtils.readProps();
        return Fake.basicFake(l.size(), 0.8f, false);
    }

    public void createFakeIndex() {
        JsonUtils.readProps().forEach(host -> {
            DbUtils dbUtils = checkDbUtils(host);
            String info = """
                    {
                        "index": {
                            "fields": ["data.countryid"]
                        },
                        "name" : "data.countryid-index",
                        "type" : "json"
                    }
                    """;
            var res = dbUtils.createIndex("fake", info);
            try {
                assert res.body() != null;
                logger.info("HOST :" + host);
                logger.info(res.body().string());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            res.close();
        });
    }

    public void fakeComplexQuery() {

        var query = """
                {
                "selector": {
                        "data.countryid": {"$gt": -1}
                    },
                    "execution_stats": true
                }
                """;

        JsonUtils.readProps().forEach(new Consumer<Host>() {
            @Override
            public void accept(Host host) {
                DbUtils dbUtils = checkDbUtils(host);

                var res = dbUtils.filterDocs("fake", query);
                try {
                    assert res.body() != null;
                    logger.info("HOST :" + host);
                    logger.info(res.body().string());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                res.close();
            }
        });
    }

    public static void main(String[] args) throws IOException {
        var app = new FakeDbUtils();
//        app.createFakeDb();
//        app.addFakeData();


//        app.createFakeIndex();

        app.fakeComplexQuery();

//
//

//        app.generateFakeData();
//        app.createIndex();
//        app.deleteFakeDb();
    }
}

package fake;

import config.model.Host;
import lombok.SneakyThrows;
import utils.DbUtils;
import utils.JsonUtils;

import java.io.IOException;
import java.util.HashMap;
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

//    public void addFakeDoc() {
//        JsonUtils.readProps().forEach(this::addFakeDoc);
//    }

    public void addFakeData(Host host, String data) {
        DbUtils dbUtils = checkDbUtils(host);
        var res = dbUtils.addDoc("fake", data);
        try {
            assert res.body() != null;
            logger.info("host at : " + host);
            logger.info(res.body().string());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        res.close();
    }
//
//
//    @SneakyThrows
//    public void generateFakeData() {
//        var l = JsonUtils.readProps();
//        var ret = Fake.basicFake(l.size(), 0.8f, false);
//        System.out.println(ret);
//        System.out.println(l.size());
//        System.out.println(ret.size());
//        for (int i = 0; i < ret.size(); i++) {
//            createFakeDb(l.get(i));
//            addFakeData(ret.get(i));
//            System.out.println("====");
//            createIndex();
//            System.out.println("====");
//            fakeComplexQuery();
//            System.out.println("=======");
//
//            var res = dbUtils.filterDocs("fake", """
//                    {
//                        "selector": {
//                            "code": {"$gt": 2}
//                        },
//                        "execution_stats": true
//                    }
//                    """);
//
//            System.out.println("+++++");
//            System.out.println(res.body().string());
//            System.out.println("++++++");
//            res.close();
//
//        }
//    }

    @SneakyThrows
    public void fakeComplexQuery() {
        var query = """
                {
                "selector": {
                        "data.countryid": {"$gt": -1}
                    },
                    "execution_stats": true
                }
                """;
        var res = dbUtils.filterDocs("fake", query);
        System.out.println(res.body().string());
        res.close();
    }

    /**
     * create index for country-idx for search the country-id
     */
    @SneakyThrows
    public void createIndex() {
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
        System.out.println(res.body().string());
        res.close();
    }

    public static void main(String[] args) throws IOException {
//        var app = new FakeDbUtils();
//
//        app.createFakeDb();

        HashMap<String, Integer> prices = new HashMap<>();

        // 往HashMap中添加映射关系
        prices.put("Shoes", 180);
        prices.put("Bag", 300);
        prices.put("Pant", 150);

        System.out.println(prices);

        System.out.println(prices.computeIfAbsent("Bag1", x -> 310));

        System.out.println(prices);

//        app.generateFakeData();
//        app.createIndex();
//        app.deleteFakeDb();
    }
}

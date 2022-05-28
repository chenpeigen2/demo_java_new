package fake;

import config.model.Host;
import lombok.SneakyThrows;
import utils.DbUtils;
import utils.JsonUtils;

import java.io.IOException;
import java.util.List;

public class FakeDbUtils {

    private DbUtils dbUtils;

    /**
     * create the fake database called fake
     */
    public void createFakeDb(Host host) {
        dbUtils = new DbUtils();
        dbUtils.setHOST(host.getHost());
        dbUtils.setPORT(host.getPort());
        System.out.println(host);
        var res = dbUtils.createDb("fake");
        res.close();
    }

    @SneakyThrows
    public void addFakeData(String data) {
        var res = dbUtils.addDoc("fake", data);
        System.out.println(res.body().string());
        res.close();
    }

    /**
     * delete the fake database named fake
     */
    public void deleteFakeDb() {
//        Host
        List<Host> l = JsonUtils.readProps();
        l.forEach(host -> {
            dbUtils = new DbUtils();
            dbUtils.setHOST(host.getHost());
            dbUtils.setPORT(host.getPort());
            var res = dbUtils.deleteDb("fake");
            try {
                System.out.println(res.body().string());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            res.close();
        });
    }

    @SneakyThrows
    public void generateFakeData() {
        var l = JsonUtils.readProps();
        var ret = Fake.basicFake(l.size(), 0.8f, false);
        System.out.println(ret);
        System.out.println(l.size());
        System.out.println(ret.size());
        for (int i = 0; i < ret.size(); i++) {
            createFakeDb(l.get(i));
            addFakeData(ret.get(i));
            System.out.println("====");
            createIndex();
            System.out.println("====");
            fakeComplexQuery();
            System.out.println("=======");

            var res = dbUtils.filterDocs("fake", """
                    {
                        "selector": {
                            "code": {"$gt": 2}
                        },
                        "execution_stats": true
                    }
                    """);

            System.out.println("+++++");
            System.out.println(res.body().string());
            System.out.println("++++++");
            res.close();

        }
    }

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
        var app = new FakeDbUtils();
        app.generateFakeData();
//        app.createIndex();
//        app.deleteFakeDb();
    }
}

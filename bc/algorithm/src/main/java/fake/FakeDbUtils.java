package fake;

import lombok.SneakyThrows;
import utils.DbUtils;
import utils.JsonUtils;
import utils.models.Host;

import java.io.IOException;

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
        var l = JsonUtils.readProps();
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

    public void generateFakeData() {
        var l = JsonUtils.readProps();
        var ret = Fake.basicFake(l.size(), 0.8f, false);
        System.out.println(ret);
        System.out.println(l.size());
        System.out.println(ret.size());
        for (int i = 0; i < ret.size(); i++) {
            createFakeDb(l.get(i));
            addFakeData(ret.get(i));
        }
    }

    public static void main(String[] args) throws IOException {
        var app = new FakeDbUtils();
        app.generateFakeData();
//        app.deleteFakeDb();
    }
}

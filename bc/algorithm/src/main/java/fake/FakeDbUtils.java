package fake;

import utils.DbUtils;

import java.io.IOException;

public class FakeDbUtils {
    public static void main(String[] args) throws IOException {
        DbUtils d = new DbUtils();

        d.createDb("sdf");

        var ans = d.addDoc("sdf1", Fake.basicFake(12, 0.8f, false).get(0));
        System.out.println(ans);
        System.out.println(ans.body().string());

        System.out.println(d.allDocs("sdf1").body().string());
    }
}

package main;

import config.Config;
import exec.Exec;
import utils.Response;

public class MultiQuery {
    static int RetryCnt;

    static {
        RetryCnt = 5;
    }

    public void queryWithTry(Config config, String condition) {
        for (int i = 0; i < RetryCnt; i++) {
            Response res = query(config, condition);
            if (Response.SUCCESS_CODE == (Integer) res.get("code")) {
                System.out.println("=========" + i + "=========");
                System.out.println(res);
                break;
            }
        }
    }

    public Response query(Config config, String condition) {
        var exec = new Exec(config);
        return exec.partition(condition);
    }
}

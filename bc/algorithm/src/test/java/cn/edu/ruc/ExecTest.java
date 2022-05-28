package cn.edu.ruc;

import config.Config;
import exec.Exec;
import org.junit.jupiter.api.Test;
import utils.Generations;
import utils.ShuffleUtils;

public class ExecTest {

    @Test
    public void testForExec() {
        Config co = new Config();
        co.setThreshold(0.89f); // set the threshold
        var app = new Exec(co);
        var ans = app.sids().toArray(String[]::new);
        System.out.println();
        var p = new Generations().optimize(co.getThreshold());
        System.out.println(p);
        String[] cut_ids = ShuffleUtils.randomChoose(ans, p.getM());
        for (String an : cut_ids) {
            System.out.println(an);
        }
    }
}

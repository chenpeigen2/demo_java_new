package exec;

import common.Reachable;
import config.Config;
import entity.Node;
import lombok.Getter;
import lombok.NonNull;
import query.Query;
import utils.MD5Utils;
import utils.QuickQueue;
import utils.Response;
import utils.ShuffleUtils;

import java.util.*;

public class Partition implements Reachable {
    @Getter
    @NonNull
    private final Config config;

    @Getter
    private Query query;

    public Partition(@NonNull Config config) {
        this.config = config;
    }

    /**
     * the core method
     */
    public Response domMethod(String condition) {
        query = new Query(config);
        String[] cut_ids = ShuffleUtils.randomChoose(sids().toArray(String[]::new), 5);
        List<Node> queries = query.query(condition, Arrays.stream(cut_ids).toList());
        return analyze(queries);
    }

    /**
     * @param queries the given queries to analyze
     */
    private Response analyze(List<Node> queries) {
        QuickQueue quickQueue = new QuickQueue();

        float len = queries.size();
        System.out.println(len);

        // data 数据
        queries.forEach(query -> {
            quickQueue.inc(query.value());
        });

        int MAX_CNT = quickQueue.getMaxKeyCnt();
        String DATA = quickQueue.getMaxKey();
        String en = MD5Utils.md5(DATA);

        float percent = MAX_CNT / len;

        System.out.println(MAX_CNT);

        if (percent < 0.5f) {
            return Response.ErrorCode();
        }

        if (percent < config.getThreshold()) {
            return Response.WeakErrorCode();
        }

        // then the answer is completely be trust
        Map<String, String> m = new HashMap<>();
        m.put(en, DATA); //  but why

        return Response.SuccessCode(m);
    }

    @Override
    public List<String> sids() {
        List<String> l = new ArrayList<>();
        l.add("a");
        l.add("b");
        l.add("c");
        l.add("d");
        l.add("e");
        l.add("f");
        l.add("g");
        l.add("h");
        l.add("i");
        l.add("j");
        l.add("k");
        l.add("l");
        l.add("m");
        l.add("n");
        l.add("o");
        l.add("p");
        l.add("q");
        l.add("r");
        l.add("s");
        l.add("t");
        l.add("u");
        l.add("v");
        l.add("w");
        l.add("x");
        l.add("y");
        l.add("z");
        return l;
    }

    public static void main(String[] args) {
        Config co = new Config();
        var app = new Partition(co);
        var ans = app.sids().toArray(String[]::new);
        System.out.println();
        String[] cut_ids = ShuffleUtils.randomChoose(ans, 5);
        for (String an : cut_ids) {
            System.out.println(an);
        }
    }
}

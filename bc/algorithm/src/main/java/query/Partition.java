package query;

import config.Config;
import entity.Node;
import lombok.Getter;
import lombok.NonNull;
import utils.ShuffleUtils;

import java.util.Arrays;
import java.util.List;

public class Partition {

    /**
     * the ids that the user can reach ,so it should be recognized as keys
     */
    private String[] ids;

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
    public void domMethod() {
        // init the query
        query = new Query(config);
        // init the service and make the config set the service (opt)
        query.loadService();
        // we find all the ids
        if (ids == null) ids = query.ids();
        // then we need to get cut ids
        String[] cut_ids = ShuffleUtils.randomChoose(ids, config);
        // we then find the answers
        List<Node> queries = query.queries(Arrays.stream(cut_ids).toList());
        analyze(queries);
    }

    /**
     * @param queries the given queries to analyze
     */
    public void analyze(List<Node> queries) {

    }
}

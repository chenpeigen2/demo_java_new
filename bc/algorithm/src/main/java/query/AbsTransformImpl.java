package query;

import query.Transform;

import java.util.List;

public abstract class AbsTransformImpl implements Transform {

    /**
     * the value threshold that value 0 < x <= 1
     */
    private float threshold;

    /**
     * a time interval
     */
    private long time_interval;

    /**
     * a service ID
     */
    private int SID;

    /**
     * the cnt of the node
     */
    private int NODE_COUNT;

    /**
     * if we want to query the data,we first should get the keys so that we can fnd this node
     */
    private List<String> NODES_KEYS;


    public void config(int SID) {
        int default_threshold = -1;
        int default_time_interval = -1;
        config(default_threshold, SID, default_time_interval);
    }

    @Override
    public void config(int threshold, int SID, int time_interval) {
        this.threshold = threshold;
        this.SID = SID;
        this.time_interval = time_interval;
    }
}

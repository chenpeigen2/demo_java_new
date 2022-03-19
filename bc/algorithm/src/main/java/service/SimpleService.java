package service;

import entity.Node;

public class SimpleService extends AbsService {


    public SimpleService(int id) {
        super(id);
    }

    /**
     * @param key the node-key
     * @return the node represent the node value of the given key
     */
    @Override
    public Node query(String key) {
        // TODO
        return null;
    }

    /**
     * @return the ids represent the node keys
     */
    @Override
    public String[] ids() {
        int sid = getSid();

        // TODO
        return null;
    }
}

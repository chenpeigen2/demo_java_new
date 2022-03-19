package service;

import entity.Node;

public interface Service {
    /**
     * @param key the node-key
     * @return the node-value
     */
    Node query(String key);

    /**
     * @return the ids -key that the service can reach
     * it can represent the M nodes KEYS
     */
    String[] ids();

    /**
     * add some tricks
     */
    default void info() {
        _info();
    }

    static void INFO() {
        // TODO
    }

    private void _info() {
        System.out.println("first, we should welcome , it's good pleasure to find it");
    }
}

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

}

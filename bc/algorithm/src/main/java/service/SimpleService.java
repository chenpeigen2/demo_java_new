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
        // simulation for only for a test
        System.out.println("""
                key key key
                """ + key);




        Node node = new Node(key, "data-success");
        return node;
    }

    /**
     * @return the ids represent the node keys
     */
    @Override
    public String[] ids() {
        int sid = getSid();
        // simulation for only for a test
        return new String[]{"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
    }
}

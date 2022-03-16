package lee.pkg20220316;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AllOne {
//    https://leetcode-cn.com/problems/all-oone-data-structure/

    // copy-left


    class Node {
        int cnt;
        Set<String> set = new HashSet<>();
        Node left, right;

        Node(int _cnt) {
            cnt = _cnt;
        }
    }

    Node hh, tt;

    Map<String, Node> map = new HashMap<>();


    public AllOne() {
        hh = new Node(-1000);
        tt = new Node(-1000);
        // init the 双向 ⛓️
        hh.right = tt;
        tt.left = hh;
    }

    // 清空节点
    void clear(Node node) {
        if (node.set.size() == 0) {
            node.left.right = node.right;
            node.right.left = node.left;
        }
    }

    public void inc(String key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.set.remove(key);
            int cnt = node.cnt;
            Node next = null;

            if (node.right.cnt == cnt + 1) {
                next = node.right;
            } else {
                next = new Node(cnt + 1);
                next.right = node.right;
                next.left = node;
                node.right.left = next;
                node.right = next;
            }

        }
    }

    public void dec(String key) {

    }

    public String getMaxKey() {
        Node node = tt.left;
        for (String s : node.set) return s;
        return "";
    }

    public String getMinKey() {
        Node node = hh.left;
        for (String s : node.set) return s;
        return "";
    }
}

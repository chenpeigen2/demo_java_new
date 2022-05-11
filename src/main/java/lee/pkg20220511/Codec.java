package lee.pkg20220511;

import java.util.*;

public class Codec {
//    https://leetcode.cn/problems/serialize-and-deserialize-bst/

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "#";
        return root.val +
                "," + serialize(root.left) +
                "," + serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        return deserialize(new LinkedList<>(Arrays.asList(arr)));
    }

    public TreeNode deserialize(List<String> list) {
        if (list.get(0).equals("#")) {
            list.remove(0);
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(list.get(0)));
        list.remove(0);
        node.left = deserialize(list);
        node.right = deserialize(list);
        return node;
    }
}

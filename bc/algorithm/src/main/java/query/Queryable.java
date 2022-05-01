package query;

import entity.Node;

import java.util.List;

public interface Queryable {
    List<Node> query(String condition, List<String> sids);
}

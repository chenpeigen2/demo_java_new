package query;

import entity.Node;

import java.util.List;

public interface Transform {
    void input();


    void config(int threshold, int SID, int time_interval);


    void query();

    List<Node> result();
}

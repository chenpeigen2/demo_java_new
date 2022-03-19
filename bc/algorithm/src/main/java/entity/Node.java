package entity;

import lombok.Data;

@Data
public class Node {
    // the has-value
    private String key;
    // the hash-md5 value
    private String value;
}

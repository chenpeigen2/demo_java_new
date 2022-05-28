package config.model;

import lombok.Data;

@Data
public class Host {
    private String sid;
    private String host;
    private int port;
}

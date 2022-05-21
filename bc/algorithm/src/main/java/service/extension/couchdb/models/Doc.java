package service.extension.couchdb.models;

import lombok.Data;

@Data
public class Doc {
    public String _id;
    public String _rev;

    // custom specific
    public int code;
    public String message;
    public Data data;

    @lombok.Data
    public static class Data {
        public int id;
        public String name;
        public String bfirstletter;
        public String logo;
        public String country;
        public int countryid;
    }
}
package service.extension;

import lombok.Data;

@Data
public abstract class ServiceHolder {
    protected String sid;

    public ServiceHolder(String sid) {
        this.sid = sid;
    }
}

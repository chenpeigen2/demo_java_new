package service;

import lombok.Data;
import service.Service;

public abstract class AbsService implements Service {

    /**
     * the SID
     */
    private int sid;

    public int getSid() {
        return sid;
    }

    public AbsService(int sid) {
        this.sid = sid;
    }
}

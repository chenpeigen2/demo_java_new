package service;

import lombok.Getter;

public abstract class AbsService implements Service {

    /**
     * the SID
     */
    @Getter
    private final int sid;

    public AbsService(int sid) {
        this.sid = sid;
    }
}

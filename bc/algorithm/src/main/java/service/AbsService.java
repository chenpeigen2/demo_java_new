package service;

import lombok.Data;
import service.Service;

public abstract class AbsService implements Service {

    /**
     * the SID
     */
    private int sid;

    private Service service;

    public int getSid() {
        return sid;
    }

    public AbsService(int sid) {
        this.sid = sid;
    }


    public Service gerService() {
        if (service == null) createService();
        return service;
    }

    /**
     * create the service but it should be abs, because we are not sure what to expect
     */
    public abstract void createService();

}

package cn.edu.ruc;

import org.junit.jupiter.api.Test;
import service.extension.couchdb.CouchDbExtension;

public class CouchDbExtensionTest {

    @Test
    public void testForAddBulkDocs() {
        CouchDbExtension couchDbExtension = new CouchDbExtension("101.201.81.221", 5988);
        couchDbExtension.createDb();
        couchDbExtension.addDocs();
    }


}

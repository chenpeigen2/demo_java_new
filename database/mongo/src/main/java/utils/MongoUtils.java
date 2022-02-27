package utils;

import com.mongodb.BasicDBObject;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;
import java.util.List;

public class MongoUtils {

    // basics ---fuck
    public static void getClient() {

        MongoClient mongoClient = MongoClients.create(("mongodb://localhost:27017"));
        List<Integer> books = Arrays.asList(27464, 747854);
        Document person = new Document("_id", "jo2")
                .append("name", "Jo Bloggs1")
                .append("address", new BasicDBObject("street", "123 Fake St1")
                        .append("city", "Faketon1")
                        .append("state", "MA1")
                        .append("zip", 123456))
                .append("books", books);


        MongoDatabase database = mongoClient.getDatabase("Examples");

        MongoCollection<Document> cl = database.getCollection("people");
        cl.insertOne(person);
    }
}

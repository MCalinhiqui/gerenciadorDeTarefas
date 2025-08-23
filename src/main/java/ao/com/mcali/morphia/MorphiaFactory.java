package ao.com.mcali.morphia;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;

import java.util.List;

public abstract class MorphiaFactory{
    public static Datastore getDataStore(){
        MongoClient mongoClient = MongoClients.create("mongodb://user:password@host:porta");
        return Morphia.createDatastore(mongoClient,"gerenciandorDeTarefas");
    }
}

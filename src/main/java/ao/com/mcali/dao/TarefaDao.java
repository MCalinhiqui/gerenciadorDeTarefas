package ao.com.mcali.dao;


import ao.com.mcali.domain.Tarefa;
import ao.com.mcali.morphia.MorphiaFactory;
import dev.morphia.Datastore;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 *
 * @author mcalinhiqui
 */
public class TarefaDao implements ITarefaDao {
    private final Datastore datastore = MorphiaFactory.getDataStore();

    @Override
    public Tarefa cadastrar(Tarefa tarefa) throws SQLException{
        return datastore.save(tarefa);
    }

    @Override
    public Tarefa consultar(String id) throws SQLException{
        AtomicReference<Tarefa> t = new AtomicReference<>();
        List<Tarefa> list = datastore.find(Tarefa.class).stream().toList();
        list.forEach(tarefa -> {
            if(tarefa.getId().equals(id)) {
                t.set(tarefa);
            }
        });
        return t.get();
    }

    @Override
    public Tarefa atualizar(Tarefa tarefa) throws SQLException{
        return datastore.save(tarefa);
    }

    @Override
    public void deletar(Tarefa tarefa) throws SQLException{
        datastore.delete(tarefa);
    }

    @Override
    public List<Tarefa> consultarTodas() throws SQLException{
        List<Tarefa> list = datastore.find(Tarefa.class).stream().toList();
        return list;
    }

}

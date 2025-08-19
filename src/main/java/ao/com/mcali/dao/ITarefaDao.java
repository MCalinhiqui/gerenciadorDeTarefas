package main.java.ao.com.mcali.dao;

import main.java.ao.com.mcali.domain.Tarefa;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author mcalinhiqui
 */
public interface ITarefaDao {
    Tarefa cadastrar(Tarefa tarefa) throws SQLException;
    
    Tarefa consultar(Long id) throws SQLException;
    
    Tarefa atualizar(Tarefa tarefa) throws SQLException;
    
    void deletar(Tarefa tarefa) throws SQLException;
    
    List<Tarefa> consultarTodas() throws SQLException;
}

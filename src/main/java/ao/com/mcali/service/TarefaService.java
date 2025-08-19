package main.java.ao.com.mcali.service;

import main.java.ao.com.mcali.dao.ITarefaDao;
import main.java.ao.com.mcali.domain.Tarefa;
import java.sql.SQLException;
import java.util.List;
import org.hibernate.exception.ConstraintViolationException;

/**
 *
 * @author mcalinhiqui
 */
public class TarefaService implements ITarefaService {

    private final ITarefaDao tarefaDao;

    public TarefaService(ITarefaDao tarefaDao) {
        this.tarefaDao = tarefaDao;
    }

    @Override
    public Tarefa cadastrar(Tarefa tarefa) throws SQLException {
        String titulo = tarefa.getTitulo();
        boolean isCadatrada = false;

        if (!titulo.equals("")) {
            for (Tarefa t : consultarTodas()) {
                if (t.getTitulo().equals(titulo)) {
                    isCadatrada = true;
                }
            }
            if (isCadatrada) {
                throw new ConstraintViolationException("", new SQLException(),"");
            } else {
                tarefa = this.tarefaDao.cadastrar(tarefa);
                return tarefa;
            }
        }
        return null;
    }

    @Override
    public Tarefa consultar(Long id) throws SQLException{
        Tarefa tarefa = tarefaDao.consultar(id);
        return tarefa;
    }

    @Override
    public Tarefa atualizar(Tarefa tarefa) throws SQLException{
        tarefa = this.tarefaDao.atualizar(tarefa);
        return tarefa;
    }

    @Override
    public void deletar(Tarefa tarefa) throws SQLException{
        tarefaDao.deletar(tarefa);
    }

    @Override
    public List<Tarefa> consultarTodas() throws SQLException{
        List<Tarefa> list = tarefaDao.consultarTodas();
        return list;
    }

}

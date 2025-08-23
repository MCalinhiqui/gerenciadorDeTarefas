/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ao.com.mcali;

import ao.com.mcali.dao.ITarefaDao;
import ao.com.mcali.dao.TarefaDao;
import ao.com.mcali.domain.Tarefa;

import java.sql.SQLException;
import java.util.List;
import java.util.Random;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Test;
/**
 *
 * @author mcalinhiqui
 */
public class TarefaTest {

    private final ITarefaDao tarefaDao;
    private Tarefa tarefa;

    public TarefaTest() {
        tarefaDao = new TarefaDao();
    }

    private void criarTarefa(String titulo, String descricao){
        Long t = new Random().nextLong(111l,222l);
        this.tarefa = new Tarefa(titulo+t, descricao);
    }

    @After
    public void end() throws SQLException {
        List<Tarefa> list = tarefaDao.consultarTodas();
        list.forEach(t -> {
            try {
                tarefaDao.deletar(t);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Test
    public void cadastrar() throws SQLException {
        criarTarefa("Teste", "Tarefa de teste");
        tarefaDao.cadastrar(this.tarefa);
        System.out.println(this.tarefa.toString());
    }

    @Test
    public void consultar() throws SQLException {
        criarTarefa("Teste", "Tarefa de teste");
        tarefaDao.cadastrar(this.tarefa);
        Tarefa tarefaConsultada = tarefaDao.consultar(this.tarefa.getId());

        assertEquals(tarefaConsultada.getId(), this.tarefa.getId());
        assertEquals(tarefaConsultada.getTitulo(), this.tarefa.getTitulo());
        assertEquals(tarefaConsultada.getEstado(), this.tarefa.getEstado());
        assertEquals(tarefaConsultada.getDescricao(), this.tarefa.getDescricao());
    }

    @Test
    public void atualizar() throws SQLException {
        criarTarefa("Teste", "Tarefa de teste23");
        tarefaDao.cadastrar(this.tarefa);

        this.tarefa.setTitulo("Modificada");

        this.tarefa = tarefaDao.atualizar(this.tarefa);

        assertEquals("Modificada", this.tarefa.getTitulo());
    }
}

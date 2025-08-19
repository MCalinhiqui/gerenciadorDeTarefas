/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ao.com.mcali;

import ao.com.mcali.dao.ITarefaDao;
import ao.com.mcali.dao.TarefaDao;
import ao.com.mcali.domain.Tarefa;

import java.util.List;
import java.util.Random;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Test;
/**
 *
 * @author mcalinhiqui
 */
public class TarefaDaoTest {

    private final ITarefaDao tarefaDao;
    private Tarefa tarefa;
    
    public TarefaDaoTest() {
       tarefaDao = new TarefaDao();
    }
    
    private void criarTarefa(String titulo, String descricao){
        Long t = new Random().nextLong(111l,222l);
        this.tarefa = new Tarefa(titulo+t, descricao);
    }
    
    @After
    public void end(){
        List<Tarefa> list = tarefaDao.consultarTodas();
        list.forEach(t -> tarefaDao.deletar(t));
    }
    
    @Test
    public void cadastrar(){
        criarTarefa("Teste", "Tarefa de teste");
        tarefaDao.cadastrar(this.tarefa);
        
        assertNotNull(this.tarefa.getId());
    }
    
    @Test
    public void consultar(){
        criarTarefa("Teste", "Tarefa de teste");
        tarefaDao.cadastrar(this.tarefa);
        Tarefa tarefaConsultada = tarefaDao.consultar(this.tarefa.getId());
        
        assertEquals(tarefaConsultada.getId(), this.tarefa.getId());
        assertEquals(tarefaConsultada.getTitulo(), this.tarefa.getTitulo());
        assertEquals(tarefaConsultada.getEstado(), this.tarefa.getEstado());
        assertEquals(tarefaConsultada.getDescricao(), this.tarefa.getDescricao());
    }
    
    @Test
    public void atualizar(){
        criarTarefa("Teste", "Tarefa de teste");
        tarefaDao.cadastrar(this.tarefa);
        
        this.tarefa.setTitulo("Modificada");
        
        this.tarefa = tarefaDao.atualizar(this.tarefa);
        
        assertEquals("Modificada", this.tarefa.getTitulo());
    }
}

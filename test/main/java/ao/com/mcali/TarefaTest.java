/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package ao.com.mcali;

import ao.com.mcali.domain.Tarefa;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author mcalinhiqui
 */
public class TarefaTest{

    @Test
    public void alterarEstado() {
        Tarefa tarefa = new Tarefa("Tarefa Test", "Esta tarefa vai servir apenas de teste");
        assertEquals("pendente",tarefa.getEstado());
        tarefa.setEstado("anulada");
        assertEquals("anulada",tarefa.getEstado());
        
    }
    
}

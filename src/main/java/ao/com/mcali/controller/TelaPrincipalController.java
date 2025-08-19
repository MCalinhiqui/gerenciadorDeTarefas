/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.ao.com.mcali.controller;

import main.java.ao.com.mcali.dao.TarefaDao;
import main.java.ao.com.mcali.domain.Tarefa;
import main.java.ao.com.mcali.service.ITarefaService;
import main.java.ao.com.mcali.service.TarefaService;
import main.java.ao.com.mcali.ui.TelaDeRegistroDialog;
import main.java.ao.com.mcali.ui.TelaPrincipalForm;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mcalinhiqui
 */
public class TelaPrincipalController {

    private final TelaPrincipalForm telaPrincipal;
    private TelaDeRegistroDialog telaDeRegistro;
    private final ITarefaService tarefaService;
    private final String[] op = {"Salvar", "Alterar", "Excluir"};

    public TelaPrincipalController(TelaPrincipalForm tela) throws SQLException {
        this.telaPrincipal = tela;
        this.tarefaService = new TarefaService(new TarefaDao());
        atualizarTela();
    }

    public void btnNovaTarefaActionPerformed() throws SQLException {
        this.telaDeRegistro = new TelaDeRegistroDialog(telaPrincipal, true, this.op[0]);
        telaDeRegistro.setLocationRelativeTo(this.telaPrincipal);
        this.telaDeRegistro.getjRadioButtonConcluida().setEnabled(false);
        this.telaDeRegistro.getjRadioButtonAnulada().setEnabled(false);
        telaDeRegistro.setVisible(true);
        atualizarTela();
    }

    public void btnEditarTarefaActionPerformed() throws SQLException {
        Tarefa tarefa = getTarefa();
        if (tarefa != null) {
            this.telaDeRegistro = new TelaDeRegistroDialog(telaPrincipal, true, this.op[1]);
            telaDeRegistro.setLocationRelativeTo(this.telaPrincipal);
            telaDeRegistro.atualizar(true);
            telaDeRegistro.setVisible(true);
            atualizarTela();
        } else {
            exibirMensagem("Selecione uma tarefa para poder editar");
        }
    }

    public void btnExcluirTarefaActionPerformed() throws SQLException {
        Tarefa tarefa = getTarefa();
        if (tarefa != null) {
            this.telaDeRegistro = new TelaDeRegistroDialog(telaPrincipal, true, this.op[2]);
            telaDeRegistro.setLocationRelativeTo(this.telaPrincipal);
            telaDeRegistro.atualizar(false);
            telaDeRegistro.setVisible(true);
            atualizarTela();
        } else {
            exibirMensagem("Selecione uma tarefa para poder excluir");
        }
    }

    public void exibirDescricao() throws SQLException {
        Tarefa tarefa = getTarefa();
        if (tarefa != null) {
            this.telaPrincipal.getjTextAreaDescricao().setText(tarefa.getDescricao());
        } else {
            this.telaPrincipal.getjTextAreaDescricao().setText("Selecione uma atarefa para viu");
        }

    }

    private void exibirMensagem(String texto) {
        this.telaPrincipal.getjLabelInformacao()
                .setText(texto);
        this.telaPrincipal.getjLabelInformacao().setVisible(true);
    }

    private void atualizarTela() throws SQLException {
        this.telaPrincipal.getjLabelInformacao().setVisible(false);
        this.telaPrincipal.getjTextAreaDescricao().setText("Selecione uma tarefa para ver a descrição");

        List<Tarefa> list = tarefaService.consultarTodas();
        String[] columns = {"Titulo", "Estado"};
        DefaultTableModel defaultTableModel = new DefaultTableModel(columns, 0);
        list.forEach(tarefa -> {
            defaultTableModel.addRow(new Object[]{tarefa.getTitulo(), tarefa.getEstado()});
        });
        this.telaPrincipal.getjTableTarefas().setModel(defaultTableModel);
    }

    public Tarefa getTarefa() throws SQLException {
        int index = this.telaPrincipal.getjTableTarefas().getSelectedRow();
        if (index >= 0) {
            String titulo = this.telaPrincipal.getjTableTarefas().getValueAt(index, 0).toString();

            for (Tarefa t : this.tarefaService.consultarTodas()) {
                if (t.getTitulo().equals(titulo)) {
                    return t;
                }
            }
        }

        return null;
    }

}

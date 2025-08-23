package ao.com.mcali.controller;

import ao.com.mcali.dao.TarefaDao;
import ao.com.mcali.domain.Tarefa;
import ao.com.mcali.service.ITarefaService;
import ao.com.mcali.service.TarefaService;
import ao.com.mcali.ui.TelaDeRegistroDialog;
import ao.com.mcali.ui.TelaPrincipalForm;

import java.sql.SQLException;
import javax.swing.*;

/**
 *
 * @author mcalinhiqui
 */
public class TelaDeRegistroController {

    private final TelaDeRegistroDialog telaDeRegistro;
    private final ITarefaService tarefaService;

    public TelaDeRegistroController(TelaDeRegistroDialog telaDeRegistro) {
        this.telaDeRegistro = telaDeRegistro;
        this.tarefaService = new TarefaService(new TarefaDao());
    }

    public void btnConfirmarClick() throws SQLException {
        switch (this.telaDeRegistro.getOp()) {
            case "Salvar" -> salvar();
            case "Alterar" -> editar();
            case "Excluir" -> excluir();
        }
    }

    public void salvar() throws SQLException {
        try {
            String titulo = telaDeRegistro.getjTextFieldTitulo().getText();
            String Descricao = this.telaDeRegistro.getjTextAreaDescricao().getText();

            Tarefa tarefa = tarefaService.cadastrar(new Tarefa(titulo, Descricao));
            if (tarefa == null) {
                exibirMensagem("Insira um titulo");
            } else {
                this.telaDeRegistro.dispose();
            }
        } catch (Exception e) {
            exibirMensagem("Já existe uma tarefa com este título, por favor insira outro.");
        }
    }

    public void editar() throws SQLException {
        try {
            TelaPrincipalForm tela = (TelaPrincipalForm) this.telaDeRegistro.getOwner();
            TelaPrincipalController telaController = tela.getTelaPrincipalController();
            Tarefa tarefa = telaController.getTarefa();
            tarefa.setTitulo(this.telaDeRegistro.getjTextFieldTitulo().getText());
            tarefa.setDescricao(this.telaDeRegistro.getjTextAreaDescricao().getText());
            this.telaDeRegistro.getButtonGroup1().getElements().asIterator().forEachRemaining(button -> {
                final JRadioButton b = (JRadioButton) button;
                if (b.isSelected()) {
                    tarefa.setEstado(b.getText().toUpperCase());
                }
            });
            int op = JOptionPane.showConfirmDialog(telaDeRegistro, "Confirmar alterações para esta tarefa?\nTitulo: " + tarefa.getTitulo() + "\nEstado: " + tarefa.getEstado(), "Editar Tarefa", 0);
            if (op == 0) {
                tarefaService.atualizar(tarefa);
                this.telaDeRegistro.dispose();
            }
        } catch (Exception e) {
            this.telaDeRegistro.getjLabelInformacao().setText("\"Já existe uma tarefa com este título!\"");
            this.telaDeRegistro.getjLabelInformacao().setVisible(true);
        }
    }

    public void excluir() throws SQLException {
        TelaPrincipalForm tela = (TelaPrincipalForm) this.telaDeRegistro.getOwner();
        TelaPrincipalController telaController = tela.getTelaPrincipalController();
        Tarefa tarefa = telaController.getTarefa();
        int op = JOptionPane.showConfirmDialog(telaDeRegistro, "Esta operação não pode ser desfeita...\nDeseja prosseguir?", "Excluir Tarefa", 0, JOptionPane.WARNING_MESSAGE);
        if (op == 0) {
            tarefaService.consultarTodas().forEach(t -> {
                if (t.getId().equals(tarefa.getId())) {
                    try {
                        tarefaService.deletar(t);
                        telaDeRegistro.dispose();
                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(telaDeRegistro, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
        }
    }

    public void btnCancelarClick() {
        telaDeRegistro.dispose();
    }

    private void exibirMensagem(String texto) {
        this.telaDeRegistro.getjLabelInformacao()
                .setText(texto);
        this.telaDeRegistro.getjLabelInformacao().setVisible(true);
    }
}

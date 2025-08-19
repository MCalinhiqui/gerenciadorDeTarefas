/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.ao.com.mcali.app;

import main.java.ao.com.mcali.ui.TelaPrincipalForm;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author mcalinhiqui
 */
public class Application {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            try {
                new TelaPrincipalForm().setVisible(true);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
    }
}

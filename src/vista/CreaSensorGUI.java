package vista;

import controlador.AgriculturaException;
import controlador.ControladorAgricultura;
import modelo.Variable;

import javax.swing.*;
import java.awt.event.*;

public class CreaSensorGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField textFieldMarca;
    private JTextField textFieldID;
    private JComboBox<Variable> comboBoxVariable;
    private JTextField textFieldIDVivero;

    public CreaSensorGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);
        setLocationRelativeTo(null);
        setTitle("Crear Sensor");

        Variable[] itemsVariable = Variable.values();
        comboBoxVariable.setModel(new DefaultComboBoxModel<Variable>(itemsVariable));

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() {
        // add your code here
        String idStr = textFieldID.getText();
        String marcaStr = textFieldMarca.getText();
        String idViveroStr = textFieldIDVivero.getText();
        int VariableIndex =  comboBoxVariable.getSelectedIndex();
        if(VariableIndex == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una variable", "Error", JOptionPane.ERROR_MESSAGE);

        }
        if(idStr.isBlank() || idViveroStr.isBlank() || marcaStr.isBlank()) {
            JOptionPane.showMessageDialog(this, "Uno o mas datos estan ausentes", "Error", JOptionPane.ERROR_MESSAGE);
        }
        try{
            int id =  Integer.parseInt(idStr);
            int idVivero =  Integer.parseInt(idViveroStr);
            Variable variable = Variable.values()[VariableIndex];
            ControladorAgricultura.getInstance().creaSensor(id,marcaStr,variable,idVivero);
            JOptionPane.showMessageDialog(this, "Sensor creado con exito");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El id del sensor o del vivero no es valido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (AgriculturaException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

        }

        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void display() {
        CreaSensorGUI dialog = new CreaSensorGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
}

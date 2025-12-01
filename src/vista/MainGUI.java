package vista;

import controlador.ControladorAgricultura;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainGUI extends javax.swing.JDialog {
    private javax.swing.JPanel contentPane;
    private javax.swing.JButton buttonOK;
    private javax.swing.JButton btnSalir;
    private JButton CrearViveroButton;
    private JButton crearSensorButton;
    private JButton listarViverosButton;
    private JButton listarSensorButton;

    public MainGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(btnSalir);
        setTitle("Sistema de Viveros y Sensores");
        setLocationRelativeTo(null);


        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                onCancel();
            }
        }, javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0), javax.swing.JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);


        CrearViveroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onCrearVivero();
            }
        });

        crearSensorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onCrearSensor();
            }
        });

        listarViverosButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onListarViveros();
            }
        });
        listarSensorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ListarSensoresGUI.display();
            }
        });
    }

    private void onListarViveros() {
        String[][] datosListado = ControladorAgricultura.getInstance().tableViveros();
        if(datosListado.length > 0) {
            String[] columnas = {"ID","Nombre","Direccion","TipoCultivo","Nro. Sensores"};
            ListarViverosGUI.display(datosListado,columnas);
        }else{
            JOptionPane.showMessageDialog(this, "No existen datos asociados","Error",JOptionPane.ERROR_MESSAGE);
        }


    }

    private void onCrearVivero() {
        CreaViverosGUI.display();


    }
    private void onCrearSensor() {
        CreaSensorGUI.display();
    }



    private void onCancel() {
        // add your code here if necessary
        dispose();
    }



    public static void main(String[] args) {
        MainGUI dialog = new MainGUI();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }


}

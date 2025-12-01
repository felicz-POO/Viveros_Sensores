package vista;

import controlador.AgriculturaException;
import controlador.ControladorAgricultura;
import modelo.TipoCultivo;

import javax.swing.*;
import java.awt.event.*;
import java.util.Date;
import java.util.zip.DataFormatException;

public class CreaViverosGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField textFieldID;
    private JTextField textFieldNombre;
    private JTextField textFieldDireccion;
    private JRadioButton organicoRadioButton;
    private JRadioButton noOrganicoRadioButton;

    public CreaViverosGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);
        setLocationRelativeTo(null);
        setTitle("Crear Vivero");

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
        String nombre = textFieldNombre.getText();
        String direccion = textFieldDireccion.getText();
        TipoCultivo tipoCultivo;

        if(organicoRadioButton.isSelected()) {
            tipoCultivo = TipoCultivo.ORGANICO;
        }else{
            tipoCultivo = TipoCultivo.NO_ORGANICO;
        }

        if(!idStr.isEmpty() && !nombre.isEmpty() && !direccion.isEmpty()) {

            try{
               int id = Integer.parseInt(idStr);
                ControladorAgricultura.getInstance().creaVivero(id, nombre, direccion, tipoCultivo);
                JOptionPane.showMessageDialog(this, "Vivero creado con exito");
            }catch(NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El ID no es valido", "Error", JOptionPane.ERROR_MESSAGE);

            }catch (AgriculturaException e){
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }


        }else{
         JOptionPane.showMessageDialog(this,"Uno o mas datos estan ausentes","Error",JOptionPane.ERROR_MESSAGE);
        }

        textFieldID.setText("");
        textFieldNombre.setText("");
        textFieldDireccion.setText("");
        organicoRadioButton.setSelected(true);

        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void display() {
        CreaViverosGUI dialog = new CreaViverosGUI();
        dialog.pack();
        dialog.setVisible(true);

    }
}

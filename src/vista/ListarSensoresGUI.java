package vista;

import controlador.ControladorAgricultura;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ListarSensoresGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTable tableSensores;
    private JTextField textFieldInicio;
    private JTextField textFieldFinal;
    private JButton aceptarButton;

    public ListarSensoresGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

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
        aceptarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onAceptar();
            }
        });
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }
    private void onAceptar() {
        String inicioStr =  textFieldInicio.getText();
        String finalStr = textFieldFinal.getText();

        if(inicioStr.isBlank() || finalStr.isBlank()){
            JOptionPane.showMessageDialog(this,"Uno o mas datos estan ausentes");
        }
        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaInicio = LocalDate.parse(inicioStr,formatter);
            LocalDate fechaFinal = LocalDate.parse(finalStr,formatter);

            if(!fechaInicio.isAfter(fechaFinal)){
                String[] nomColumnas = {"ID","Marca","Variable","Medicion promedio","Nombre Vivero"};
                String[][] datosSensores = ControladorAgricultura.getInstance().tableSensores(fechaInicio,fechaFinal);
                if(datosSensores.length>0){
                    tableSensores.setModel(new javax.swing.table.DefaultTableModel(datosSensores,nomColumnas));
                }else{
                    JOptionPane.showMessageDialog(this,"No hay datos encontrados");
                }
            }else{
                JOptionPane.showMessageDialog(this, "La fecha de inicio es posterior a la fecha de fin","Error",JOptionPane.ERROR_MESSAGE);
            }


        }catch(DateTimeParseException e){
            JOptionPane.showMessageDialog(this,"Error al momento de parsear uno o mas fechas","Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void display() {
        ListarSensoresGUI dialog = new ListarSensoresGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
}

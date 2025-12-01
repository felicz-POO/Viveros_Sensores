package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.event.*;

public class ListarViverosGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTable tableDatos;

    public ListarViverosGUI(String[][] datosListado, String[] columnas) {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonCancel);
        setLocationRelativeTo(null);
        setTitle("Listar Viveros");

        TableModel tableModel = new DefaultTableModel(datosListado, columnas);
        tableDatos.setModel(tableModel);
        DefaultTableCellRenderer rightRendered = new DefaultTableCellRenderer();
        rightRendered.setHorizontalAlignment(JLabel.RIGHT);

        for (int i = 0; i < tableDatos.getColumnCount(); i++) {
            tableDatos.getColumnModel().getColumn(i)
                    .setCellRenderer(rightRendered);
        }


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



    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void display(String[][]datos, String[] columnas) {
        ListarViverosGUI dialog = new ListarViverosGUI(datos,columnas);
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FrmHojaVida extends JFrame {
    private JLabel lblTitulo;
    private JLabel lblNombre;
    private JTextField txtNombre;
    private JTextField txtCedula;
    private JLabel lblCedula;
    private JTextField txtTelefono;
    private JTextField txtFechaNacimiento;
    private JTextField txtCorreo;
    private JLabel lblTlf;
    private JLabel lblFechaNacimiento;
    private JLabel lblCorreo;
    private JComboBox cbxEstudios;
    private JLabel lblNivelEstudios;
    private JLabel lblTituloObtenido;
    private JTextField txtTituloObtenido;
    private JLabel lblInstitucion;
    private JTextField txtInstitucion;
    private JLabel lblAnioFin;
    private JTextField txtAnioFin;
    private JLabel lblExperiencia;
    private JLabel lblTituloUni;
    private JTextField txtNomEmpresa;
    private JTextField txtCargo;
    private JTextField txtTiempoTrabajado;
    private JTextField txtEmpresa;
    private JLabel lblEmpresa;
    private JLabel lblCargo;
    private JLabel lblTiempoTra;
    private JLabel lblFuncion;
    private JLabel lblHabilidades;
    private JLabel lblHabla;
    private JTextArea txtABlandas;
    private JTextArea txtAreaTec;
    private JLabel LBLidioma;
    private JTextField txtIdiomaHablado;
    private JLabel lblNivelIdiom;
    private JComboBox cbxNivel;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnSalir;
    private JPanel panel1;

    public FrmHojaVida() throws HeadlessException {
        setTitle("Hoja de Vida");
        setContentPane(panel1);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarDatos();
            }
        });
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // JTextField
                txtNombre.setText("");
                txtCedula.setText("");
                txtTelefono.setText("");
                txtFechaNacimiento.setText("");
                txtCorreo.setText("");
                txtTituloObtenido.setText("");
                txtInstitucion.setText("");
                txtAnioFin.setText("");
                txtNomEmpresa.setText("");
                txtCargo.setText("");
                txtTiempoTrabajado.setText("");
                txtEmpresa.setText("");
                txtIdiomaHablado.setText("");

                //JTextArea
                txtABlandas.setText("");
                txtAreaTec.setText("");

                //volver al primer elemento
                cbxEstudios.setSelectedIndex(0);
                cbxNivel.setSelectedIndex(0);

                txtNombre.requestFocus();
            }
        });
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        FrmHojaVida.this, "¿Desea salir del programa?", "Salir",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcion == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

    }

    public static void main(String[] args) {
        FrmHojaVida frmHojaVida = new FrmHojaVida();
        frmHojaVida.setVisible(true);
    }

    private void guardarDatos() {
        String nombreCompleto = txtNombre.getText();
        String cedula = txtCedula.getText();
        String telefono = txtTelefono.getText();
        String fechaNacimiento = txtFechaNacimiento.getText();
        String correo = txtCorreo.getText();
        String nivelEstudios = cbxEstudios.getSelectedItem().toString();
        String tituloObtenido = txtTituloObtenido.getText();
        String institucion = txtInstitucion.getText();
        String anioFin = txtAnioFin.getText();
        String nomEmpresa = txtNomEmpresa.getText();
        String cargo = txtCargo.getText();
        String tiempoTrabajado = txtTiempoTrabajado.getText();
        String funcion = txtEmpresa.getText();
        String habilidadesT = txtAreaTec.getText();
        String habilidadesB=txtABlandas.getText();
        String idiomaHablado = txtIdiomaHablado.getText();
        String nivelIdioma = cbxNivel.getSelectedItem().toString();
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("HojaDeVida.txt"));

            bw.write("HOJA DE VIDA");
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Nombre Completo: " + nombreCompleto);
            bw.newLine();
            bw.write("Cedula: " + cedula);
            bw.newLine();
            bw.write("Telefono: " + telefono);
            bw.newLine();
            bw.write("Fecha de Nacimiento: " + fechaNacimiento);
            bw.newLine();
            bw.write("Correo: " + correo);
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Formacion Academica");
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Nivel de Estudios: " + nivelEstudios);
            bw.newLine();
            bw.write("Titulo Obtenido: " + tituloObtenido);
            bw.newLine();
            bw.write("Institucion: " + institucion);
            bw.newLine();
            bw.write("Año de finalizacion: " + anioFin);
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Experiencia Laboral");
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Nombre de la Empresa: " + nomEmpresa);
            bw.newLine();
            bw.write("Cargo: " + cargo);
            bw.newLine();
            bw.write("Tiempo trabajado: " + tiempoTrabajado);
            bw.newLine();
            bw.write("Funcion en la Empresa: " + funcion);
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Habilidades");
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Habilidades Blandas: ");
            bw.newLine();
            bw.write(habilidadesB);
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Habilidades Tecnicas: ");
            bw.newLine();
            bw.write(habilidadesT);
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Idiomas");
            bw.newLine();
            bw.write("======================");
            bw.newLine();
            bw.write("Idioma Hablado: "+idiomaHablado+"\n");
            bw.newLine();
            bw.write("Nivel de Habla: "+nivelIdioma);
            bw.newLine();
            bw.close();
            JOptionPane.showMessageDialog(
                    this,
                    "Datos guardados correctamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar archivo: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        }


    }
}
package proyectofinalpcs;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class VentanaMisRutinas extends javax.swing.JFrame {
    //Atributos
    private VentanaPrincipal ventanaPrincipal;
    private Usuario usuarioActivo;
    private GestorRutinas gestorRutinas;
    private final ArrayList<Rutina> rutinasUsuario = new ArrayList<>();
    private final DefaultListModel<String> modeloRutinas = new DefaultListModel<>();
    private final DefaultListModel<String> modeloEjercicios = new DefaultListModel<>();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaMisRutinas.class.getName());

    // Constructor para abrir la ventana desde NetBeans
    public VentanaMisRutinas() {
        initComponents();
        configurarVentana();
        inicializarListas();
    }

    // Constructor para abrir la ventana con los datos del usuario
    public VentanaMisRutinas(
            VentanaPrincipal ventanaPrincipal,
            Usuario usuarioActivo,
            GestorRutinas gestorRutinas) {
        this();
        this.ventanaPrincipal = ventanaPrincipal;
        this.usuarioActivo = usuarioActivo;
        this.gestorRutinas = gestorRutinas;
        cargarRutinas();
    }
    
    //Método para configurar las propiedades de la ventana
    private void configurarVentana() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Mis rutinas - Fidness");
    }
    
    //Método para configurar los modelos de las listas
    private void inicializarListas() {
        listRutinasGuardadas.setModel(modeloRutinas);
        listEjercicios.setModel(modeloEjercicios);
        listRutinasGuardadas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        listEjercicios.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        //Detecta cuando el usuario selecciona una rutina
        listRutinasGuardadas.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarEjerciciosRutina();
            }
        });
    }
    
    //Método para recuperar las rutinas del usuario desde el servidor
    private void cargarRutinas() {
        rutinasUsuario.clear();
        modeloRutinas.clear();
        modeloEjercicios.clear();
        try {
            rutinasUsuario.addAll(gestorRutinas.consultarRutinas(usuarioActivo.getIdUsuario())
            );
            //Muestra los nombres de las rutinas
            for (Rutina rutina : rutinasUsuario) {
                modeloRutinas.addElement(rutina.getNombre());
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this,"No se pudieron consultar las rutinas: " + e.getMessage(),"Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    //Método para mostrar los ejercicios de la rutina seleccionada
    private void mostrarEjerciciosRutina() {
        modeloEjercicios.clear();
        int indice = listRutinasGuardadas.getSelectedIndex();
        if (indice == -1) {
            return;
        }
        Rutina rutina = rutinasUsuario.get(indice);
        for (Ejercicio ejercicio : rutina.getEjercicios()) {
            modeloEjercicios.addElement(ejercicio.getNombre() + " - "+ ejercicio.obtenerTipo()
            );
        }
    }

    //Método para eliminar la rutina seleccionada
    private void eliminarRutina() {
        int indice = listRutinasGuardadas.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(this,"Debe seleccionar una rutina para eliminar"
            );
            return;
        }
        Rutina rutina = rutinasUsuario.get(indice);
        int confirmacion = JOptionPane.showConfirmDialog(
                this,"¿Está seguro de eliminar la rutina "+ rutina.getNombre() + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            boolean eliminada = gestorRutinas.eliminarRutina(
                    usuarioActivo.getIdUsuario(),rutina.getIdRutina()
            );
            if (eliminada) {
                JOptionPane.showMessageDialog(this,"Rutina eliminada correctamente"
                );
                cargarRutinas();
            } else {
                JOptionPane.showMessageDialog(this,"No se encontró la rutina que desea eliminar"
                );
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this,"No se pudo eliminar la rutina: " + e.getMessage(),"Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    //Método para regresar al panel principal
    private void volverAlPanelPrincipal() {
        if (ventanaPrincipal != null) {
            ventanaPrincipal.setVisible(true);
            ventanaPrincipal.toFront();
        }
        dispose();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        appName = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblRutinasGuardadas = new javax.swing.JLabel();
        lblEjercicios = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listRutinasGuardadas = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        listEjercicios = new javax.swing.JList<>();
        btnEliminar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        appName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        appName.setText("Fidness");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTitulo.setText("Mis rutinas");

        lblRutinasGuardadas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblRutinasGuardadas.setText("Rutinas guardadas");

        lblEjercicios.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEjercicios.setText("Ejercicios");

        listRutinasGuardadas.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listRutinasGuardadas);

        listEjercicios.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(listEjercicios);

        btnEliminar.setBackground(new java.awt.Color(255, 153, 153));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnVolver.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblRutinasGuardadas, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                        .addComponent(jScrollPane1))
                    .addComponent(btnEliminar))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblEjercicios)
                        .addGap(107, 107, 107))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnVolver)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(59, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(213, 213, 213)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(appName))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(appName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitulo)
                .addGap(39, 39, 39)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRutinasGuardadas)
                    .addComponent(lblEjercicios))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1))
                .addGap(51, 51, 51)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVolver)
                    .addComponent(btnEliminar))
                .addGap(92, 92, 92))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 429, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminarRutina();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        volverAlPanelPrincipal();
    }//GEN-LAST:event_btnVolverActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaMisRutinas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appName;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblEjercicios;
    private javax.swing.JLabel lblRutinasGuardadas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JList<String> listEjercicios;
    private javax.swing.JList<String> listRutinasGuardadas;
    // End of variables declaration//GEN-END:variables
}

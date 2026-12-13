package proyectofinalpcs;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import java.io.*;

public class VentanaCrearRutina extends javax.swing.JFrame {
    private Usuario usuarioActivo;
    private GestorEjercicios gestorEjercicios;
    private GestorRutinas gestorRutinas;
    private final ArrayList<Ejercicio> ejerciciosDisponibles = new ArrayList<>();
    private final ArrayList<Ejercicio> ejerciciosSeleccionados = new ArrayList<>();
    private final DefaultListModel<String> modeloDisponibles = new DefaultListModel<>();
    private final DefaultListModel<String> modeloRutina = new DefaultListModel<>();
    private VentanaPrincipal ventanaPrincipal;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaCrearRutina.class.getName());

    //Constructor para abrir la ventana desde NetBeans
    public VentanaCrearRutina() {
        initComponents();
        configurarVentana();
        inicializarListas();
    }

    //Constructor para abrir la ventana con los datos del usuario
    public VentanaCrearRutina(
            VentanaPrincipal ventanaPrincipal,
            Usuario usuarioActivo,
            GestorEjercicios gestorEjercicios,
            GestorRutinas gestorRutinas) {
        this();
        this.ventanaPrincipal = ventanaPrincipal;
        this.usuarioActivo = usuarioActivo;
        this.gestorEjercicios = gestorEjercicios;
        this.gestorRutinas = gestorRutinas;
        cargarEjerciciosDisponibles();
    }
    
    //Método para configurar las propiedades y acciones de la ventana
    private void configurarVentana() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Crear rutina - Fidness");
        btnCancelar.addActionListener(e -> volverAlPanelPrincipal());
    }
    //Método para configurar los modelos de las listas
    private void inicializarListas() {
        listDisponibles.setModel(modeloDisponibles);
        listMiRutina.setModel(modeloRutina);
        listDisponibles.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listMiRutina.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    //Método para cargar los ejercicios del catálogo
    private void cargarEjerciciosDisponibles() {
        ejerciciosDisponibles.clear();
        modeloDisponibles.clear();
        ejerciciosDisponibles.addAll(gestorEjercicios.consultarEjercicios()
        );
        for (Ejercicio ejercicio : ejerciciosDisponibles) {
            modeloDisponibles.addElement(ejercicio.getNombre() + " - " + ejercicio.obtenerTipo()
            );
        }
        if (ejerciciosDisponibles.isEmpty()) {
            JOptionPane.showMessageDialog(this,"No hay ejercicios disponibles en el catálogo"
            );
        }
    }

    //Método para agregar un ejercicio a la rutina
    private void agregarEjercicio() {
        int indice = listDisponibles.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(this,"Debe seleccionar un ejercicio"
                );
            return;
        }
        Ejercicio ejercicio = ejerciciosDisponibles.get(indice);
        //Comprueba que el ejercicio no esté agregado
        for (Ejercicio seleccionado : ejerciciosSeleccionados) {
            if (seleccionado.getIdEjercicio() == ejercicio.getIdEjercicio()) {
                JOptionPane.showMessageDialog(this,"Este ejercicio ya forma parte de la rutina"
                    );
                return;
            }
        }
        ejerciciosSeleccionados.add(ejercicio);
        modeloRutina.addElement(ejercicio.getNombre() + " - " + ejercicio.obtenerTipo()
            );
    }
    
    //Método para eliminar un ejercicio de la rutina
    private void quitarEjercicio() {
        int indice = listMiRutina.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(this,"Debe seleccionar un ejercicio para quitar"
            );
            return;
        }
        ejerciciosSeleccionados.remove(indice);
        modeloRutina.remove(indice);
    }
    
    //Método para guardar la rutina en la base de datos
    private void guardarRutina() {
        String nombre = txtRutinaName.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Debe ingresar un nombre para la rutina"
            );
            return;
        }
        if (ejerciciosSeleccionados.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Debe agregar al menos un ejercicio."
            );
            return;
        }
        Rutina nuevaRutina = new Rutina(nombre);
        for (Ejercicio ejercicio : ejerciciosSeleccionados) {
            nuevaRutina.agregarEjercicio(ejercicio);
        }
        try {
            gestorRutinas.crearRutina(usuarioActivo.getIdUsuario(),nuevaRutina
            );
            JOptionPane.showMessageDialog(this,"Rutina guardada correctamente"
            );
            volverAlPanelPrincipal();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this,"No se pudo guardar la rutina: " + e.getMessage(),"Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    //Método para regresar a la ventana principal
    private void volverAlPanelPrincipal() {
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.toFront();
        dispose();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        appName = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblNombreRutina = new javax.swing.JLabel();
        txtRutinaName = new javax.swing.JTextField();
        lblDisponibles = new javax.swing.JLabel();
        lblMiRutina = new javax.swing.JLabel();
        btnQuitar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        listDisponibles = new javax.swing.JList<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        listMiRutina = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        appName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        appName.setText("Fidness");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTitulo.setText("Crear rutina");

        lblNombreRutina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombreRutina.setText("Nombre de la rutina");

        lblDisponibles.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDisponibles.setText("Ejercicios disponibles");

        lblMiRutina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMiRutina.setText("Mi rutina");

        btnQuitar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnQuitar.setText("Quitar");
        btnQuitar.addActionListener(this::btnQuitarActionPerformed);

        btnAgregar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnGuardar.setBackground(new java.awt.Color(153, 255, 153));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnGuardar.setText("Guardar rutina");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(255, 153, 153));
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        listDisponibles.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane3.setViewportView(listDisponibles);

        listMiRutina.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane4.setViewportView(listMiRutina);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(252, 252, 252)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addComponent(appName)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(lblNombreRutina)
                        .addGap(18, 18, 18)
                        .addComponent(txtRutinaName, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(69, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(btnAgregar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(btnGuardar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblDisponibles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane3))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(169, 169, 169)
                                .addComponent(lblMiRutina))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(170, 170, 170)
                                .addComponent(btnCancelar)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(82, 82, 82))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnQuitar)
                                .addGap(122, 122, 122))))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(appName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitulo)
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreRutina)
                    .addComponent(txtRutinaName, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDisponibles)
                    .addComponent(lblMiRutina))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4)
                    .addComponent(jScrollPane3))
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnQuitar)
                    .addComponent(btnAgregar))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        agregarEjercicio();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        quitarEjercicio();
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarRutina();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VentanaCrearRutina().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appName;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblDisponibles;
    private javax.swing.JLabel lblMiRutina;
    private javax.swing.JLabel lblNombreRutina;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JList<String> listDisponibles;
    private javax.swing.JList<String> listMiRutina;
    private javax.swing.JTextField txtRutinaName;
    // End of variables declaration//GEN-END:variables
}

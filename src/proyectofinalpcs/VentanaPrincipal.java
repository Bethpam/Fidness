package proyectofinalpcs;

public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    // Atributos necesarios para administrar la información de la ventana.
    private Usuario usuarioActivo;
    private GestorUsuarios gestorUsuarios;
    private GestorEjercicios gestorEjercicios;
    private GestorRutinas gestorRutinas;

    // Constructor que recibe el usuario y el gestor de ejercicios.
    public VentanaPrincipal(Usuario usuarioActivo, GestorUsuarios gestorUsuarios,
                        GestorEjercicios gestorEjercicios) {
        initComponents();
        this.usuarioActivo = usuarioActivo;
        this.gestorUsuarios = gestorUsuarios;
        this.gestorEjercicios = gestorEjercicios;
        this.gestorRutinas = new GestorRutinas();
        //Mostrar el nombre del usuario que inició sesión.
        describeFuntionScreen.setText("Bienvenido(a), " + usuarioActivo.getNombre()
        );
        //Cargar los ejercicios disponibles en la lista.
        cargarCatalogo();
        //Conectar el botón para crear una rutina.
        createRoutineButton.addActionListener(this::createRoutineButtonActionPerformed
        );
        setTitle("Fidness - Panel principal");
        setLocationRelativeTo(null);
    }
    
    //Método para cargar los ejercicios del catálogo en la lista de la ventana.
    private void cargarCatalogo() {
    javax.swing.DefaultListModel<String> modelo =new javax.swing.DefaultListModel<>();
    for (Ejercicio ejercicio : gestorEjercicios.consultarEjercicios()) {
        modelo.addElement(ejercicio.getNombre() + " - "+ ejercicio.obtenerTipo()
        );
    }
    excList.setModel(modelo);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        appName = new javax.swing.JLabel();
        describeFuntionScreen = new javax.swing.JLabel();
        catalogo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        excList = new javax.swing.JList<>();
        createRoutineButton = new javax.swing.JButton();
        logOutButton = new javax.swing.JButton();
        btnMisRutinas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        appName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        appName.setText("Fidness");

        describeFuntionScreen.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        describeFuntionScreen.setText("Bienvenido(a)");

        catalogo.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        catalogo.setText("Ejercicios Disponibles");

        jScrollPane1.setViewportView(excList);

        createRoutineButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        createRoutineButton.setText("Crear rutina");

        logOutButton.setBackground(new java.awt.Color(255, 153, 153));
        logOutButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        logOutButton.setText("Cerrar Sesión");
        logOutButton.addActionListener(this::logOutButtonActionPerformed);

        btnMisRutinas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnMisRutinas.setText("Mis rutinas");
        btnMisRutinas.addActionListener(this::btnMisRutinasActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(149, 149, 149)
                        .addComponent(appName))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addComponent(describeFuntionScreen))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(catalogo)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(createRoutineButton)
                                .addGap(18, 18, 18)
                                .addComponent(btnMisRutinas))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(62, 62, 62)
                                .addComponent(logOutButton)))))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(appName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(describeFuntionScreen)
                .addGap(21, 21, 21)
                .addComponent(catalogo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(createRoutineButton)
                    .addComponent(btnMisRutinas))
                .addGap(18, 18, 18)
                .addComponent(logOutButton)
                .addContainerGap(37, Short.MAX_VALUE))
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
    
    //Abre la ventana para crear una rutina
    private void createRoutineButtonActionPerformed(java.awt.event.ActionEvent evt) {
        VentanaCrearRutina ventana = new VentanaCrearRutina(
                this,
                usuarioActivo,
                gestorEjercicios,
                gestorRutinas
        );
        ventana.setVisible(true);
    }
    
    private void logOutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logOutButtonActionPerformed
    //Cerrar la ventana principal
    this.dispose();
    //Volver al inicio de sesión conservando los gestores
    VentanaInicioSesion ventana =new VentanaInicioSesion(gestorUsuarios, gestorEjercicios);
    ventana.setVisible(true);
    }//GEN-LAST:event_logOutButtonActionPerformed

    private void btnMisRutinasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMisRutinasActionPerformed
        VentanaMisRutinas ventana = new VentanaMisRutinas(
            this,
            usuarioActivo,
            gestorRutinas
    );
    ventana.setVisible(true);
    }//GEN-LAST:event_btnMisRutinasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appName;
    private javax.swing.JButton btnMisRutinas;
    private javax.swing.JLabel catalogo;
    private javax.swing.JButton createRoutineButton;
    private javax.swing.JLabel describeFuntionScreen;
    private javax.swing.JList<String> excList;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton logOutButton;
    // End of variables declaration//GEN-END:variables
}
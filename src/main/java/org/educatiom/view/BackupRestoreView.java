package org.educatiom.view;

import org.educatiom.backup.Backup;
import org.educatiom.restore.Restore;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

/**
 * Clase que representa la interfaz de usuario (vista) de la aplicación para
 * realizar copias de seguridad y restauraciones de una base de datos.
 */
public class BackupRestoreView extends JFrame {
    private JPanel mainPanel;
    private JButton btnBackup;
    private JButton btnRestore;

    private final Backup backupInstance = Backup.getInstance();
    private final Restore restoreInstance = Restore.getInstance();

    /**
     * Constructor de la vista de la aplicación.
     * <p>
     * Inicializa los componentes de la interfaz de usuario y configura las propiedades
     * básicas de la ventana, como el título y el comportamiento de cierre.
     * </p>
     */
    public BackupRestoreView() {
        initComponents();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Backup de la Base de Datos");
        this.add(mainPanel);
        this.pack();
        this.setVisible(true);
    }

    /**
     * Inicializa y organiza los componentes de la interfaz de usuario.
     * <p>
     * Se encarga de crear los paneles y botones, y de configurar su disposición
     * y estilo.
     * </p>
     */
    public void initComponents() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        //Botón Backup
        btnBackup = new JButton("Crear Backup");
        btnBackup.setPreferredSize(new Dimension(200, 30));
        mainPanel.add(btnBackup);

        //Botón Restore
        btnRestore = new JButton("Crear Restore");
        btnBackup.setPreferredSize(new Dimension(200, 30));
        mainPanel.add(btnRestore);

        addBackupButtonListener();
        addRestoreButtonListener();

    }

    /**
     * Agrega el manejador de eventos (listener) al botón de crear backup.
     * <p>
     * Define la acción a ejecutar cuando se hace clic en el botón de backup,
     * llamando al método `createBackup()` y mostrando un mensaje de éxito o error
     * al usuario.
     * </p>
     */
    public void addBackupButtonListener() {
        btnBackup.addActionListener(e -> {
            try {
                backupInstance.createBackup();
                JOptionPane.showMessageDialog(null, "Respaldo creado con Éxito");

            } catch (IOException | InterruptedException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error de conexión: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        });
    }


    /**
     * Agrega el manejador de eventos (listener) al botón de crear restauración.
     * <p>
     * Define la acción a ejecutar cuando se hace clic en el botón de restauración,
     * llamando al método `createRestore()` y mostrando un mensaje de éxito o error
     * al usuario.
     * </p>
     */
    public void addRestoreButtonListener() {
        btnRestore.addActionListener(e -> {
            try {
                restoreInstance.createRestore();
                JOptionPane.showMessageDialog(null, "Restauración creada con Éxito");

            } catch (IOException | InterruptedException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error de conexión: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

    }
}

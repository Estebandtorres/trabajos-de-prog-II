import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;


public class Ejercicio3 extends JFrame {

    private JLabel labelOpciones;

    public Ejercicio3() {
        setTitle("Ejercicio 3 - Panel de Preferencias");
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        panel.setBackground(new Color(245, 245, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        labelOpciones = new JLabel("Opciones seleccionadas: Ninguna");
        labelOpciones.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelOpciones.setForeground(new Color(60, 60, 80));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(labelOpciones, gbc);

        
        JButton botonConfigurar = new JButton("⚙  Configurar Preferencias");
        botonConfigurar.setFont(new Font("SansSerif", Font.BOLD, 13));
        botonConfigurar.setBackground(new Color(75, 105, 200));
        botonConfigurar.setForeground(Color.WHITE);
        botonConfigurar.setFocusPainted(false);
        botonConfigurar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonConfigurar.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        botonConfigurar.addActionListener(e -> {
            
            DialogoPreferencias dialogo = new DialogoPreferencias(this);
            dialogo.setVisible(true);
            
            String seleccionadas = dialogo.getOpcionesSeleccionadas();
            labelOpciones.setText("Opciones seleccionadas: " + 
                (seleccionadas.isEmpty() ? "Ninguna" : seleccionadas));
        });

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panel.add(botonConfigurar, gbc);

        add(panel);
        setVisible(true);
    }

    
    static class DialogoPreferencias extends JDialog {

        private JCheckBox checkModoOscuro;
        private JCheckBox checkNotificaciones;
        private JCheckBox checkAutoguardado;
        private String opcionesSeleccionadas = "";

        public DialogoPreferencias(JFrame padre) {
            super(padre, "Configurar Preferencias", true); 
            setSize(320, 260);
            setLocationRelativeTo(padre);
            setResizable(false);

            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));
            panel.setBackground(new Color(250, 250, 255));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.anchor = GridBagConstraints.WEST;
            gbc.insets = new Insets(6, 4, 6, 4);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridx = 0; gbc.gridwidth = 1;

            JLabel titulo = new JLabel("Selecciona tus preferencias:");
            titulo.setFont(new Font("SansSerif", Font.BOLD, 13));
            titulo.setForeground(new Color(50, 50, 80));
            gbc.gridy = 0;
            panel.add(titulo, gbc);

            
            checkModoOscuro = new JCheckBox(" Modo Oscuro");
            checkModoOscuro.setFont(new Font("SansSerif", Font.PLAIN, 13));
            checkModoOscuro.setBackground(new Color(250, 250, 255));
            gbc.gridy = 1;
            panel.add(checkModoOscuro, gbc);

            checkNotificaciones = new JCheckBox(" Notificaciones");
            checkNotificaciones.setFont(new Font("SansSerif", Font.PLAIN, 13));
            checkNotificaciones.setBackground(new Color(250, 250, 255));
            gbc.gridy = 2;
            panel.add(checkNotificaciones, gbc);

            checkAutoguardado = new JCheckBox(" Autoguardado");
            checkAutoguardado.setFont(new Font("SansSerif", Font.PLAIN, 13));
            checkAutoguardado.setBackground(new Color(250, 250, 255));
            gbc.gridy = 3;
            panel.add(checkAutoguardado, gbc);

           
            JButton botonAceptar = new JButton("Aceptar");
            botonAceptar.setFont(new Font("SansSerif", Font.BOLD, 13));
            botonAceptar.setBackground(new Color(60, 160, 100));
            botonAceptar.setForeground(Color.WHITE);
            botonAceptar.setFocusPainted(false);
            botonAceptar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            botonAceptar.setBorder(BorderFactory.createEmptyBorder(7, 20, 7, 20));

            botonAceptar.addActionListener(e -> {
                List<String> seleccionadas = new ArrayList<>();
                if (checkModoOscuro.isSelected())     seleccionadas.add("Modo Oscuro");
                if (checkNotificaciones.isSelected()) seleccionadas.add("Notificaciones");
                if (checkAutoguardado.isSelected())   seleccionadas.add("Autoguardado");
                opcionesSeleccionadas = String.join(", ", seleccionadas);
                dispose(); 
            });

            gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.insets = new Insets(15, 4, 4, 4);
            panel.add(botonAceptar, gbc);

            add(panel);
        }

        public String getOpcionesSeleccionadas() {
            return opcionesSeleccionadas;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio3::new);
    }
}

package com.hotelera; 

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FormularioReserva extends JFrame {

    
    private JTextField txtNombre, txtDni, txtTelefono;
    private JComboBox<String> comboHabitacion;
    private JButton btnGuardar;

    public FormularioReserva() {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Registro de Reserva");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); 
        
        
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 15));
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));
        panel.setBackground(new Color(245, 245, 245)); 

        
        Font fontLabels = new Font("Segoe UI", Font.BOLD, 12);
        
        
        panel.add(crearEtiqueta("Nombre del Cliente:", fontLabels));
        txtNombre = new JTextField();
        panel.add(txtNombre);

        panel.add(crearEtiqueta("DNI:", fontLabels));
        txtDni = new JTextField();
        panel.add(txtDni);

        panel.add(crearEtiqueta("Teléfono:", fontLabels));
        txtTelefono = new JTextField();
        panel.add(txtTelefono);

        panel.add(crearEtiqueta("Habitación:", fontLabels));
        String[] habitaciones = {"Simple", "Doble", "Suite"};
        comboHabitacion = new JComboBox<>(habitaciones);
        panel.add(comboHabitacion);

        
        panel.add(new JLabel()); 
        btnGuardar = new JButton("Guardar Reserva");
        btnGuardar.setBackground(new Color(41, 128, 185)); 
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panel.add(btnGuardar);

        add(panel);

        
        btnGuardar.addActionListener(e -> validarYGuardar());
    }

    
    private JLabel crearEtiqueta(String texto, Font font) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(font);
        return lbl;
    }

    private void validarYGuardar() {
        if (txtNombre.getText().trim().isEmpty() || txtDni.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Error: El Nombre y el DNI son obligatorios.", "Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, "Reserva registrada con éxito para: " + txtNombre.getText(), "Confirmación", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new FormularioReserva().setVisible(true));
    }
}
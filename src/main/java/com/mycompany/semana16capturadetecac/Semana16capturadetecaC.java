package com.mycompany.semana16capturadetecac;

/**
 *
 * @author Will Mzzl
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Semana16capturadetecaC extends JFrame {

    // los componentes
    private JList<String> lista;
    private JButton boton;

    public Semana16capturadetecaC() {
        // Titulo de la ventana
        setTitle("Semana 16 - Captura de tecla 'C'");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Crear una lista con algunos elementos
        String[] datos = {"Elemento 1", "Elemento 2", "Elemento 3", "Elemento 4"};
        lista = new JList<>(datos);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0); // Selecciona el primer elemento por defecto
        add(new JScrollPane(lista), BorderLayout.CENTER);

        // Crear un boton
        boton = new JButton("Presiona la tecla 'C'");
        add(boton, BorderLayout.SOUTH);

        // Captura de la tecla 'C' usando KeyListener
        lista.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Si la tecla presionada es 'C' o 'c'
                if (e.getKeyChar() == 'c' || e.getKeyChar() == 'C') {
                    // Mostrar mensaje en consola y en pantalla
                    System.out.println("Se presiono la tecla 'C' sobre: " + lista.getSelectedValue());
                    JOptionPane.showMessageDialog(
                        null,
                        "Tecla 'C' detectada sobre: " + lista.getSelectedValue()
                    );
                }
            }
        });

        // Mostrar la ventana en el centro
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Ejecutar la aplicacion
        new Semana16capturadetecaC();
    }
}

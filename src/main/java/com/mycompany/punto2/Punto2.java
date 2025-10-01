/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.punto2;
import javax.swing.JOptionPane;
import AnalizadorNotas.AnalizadorNotas;

/**
 *
 * @author hugo_ale.chavarro
 */
public class Punto2 {

    public static void main(String[] args) {
        double[] notasFinales = new double[5];

        for (int i = 0; i < 5; i++) {
            String input = JOptionPane.showInputDialog("Ingrese la nota final " + (i + 1) + ":");
            notasFinales[i] = Double.parseDouble(input);
        }

        AnalizadorNotas analizador = new AnalizadorNotas(notasFinales);

        int aprobados = analizador.contarAprobados();

        JOptionPane.showMessageDialog(null, "El número de notas mayores o iguales a 3.0 es: " + aprobados);
    }
}
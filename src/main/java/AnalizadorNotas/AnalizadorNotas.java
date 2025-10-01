/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AnalizadorNotas;

/**
 *
 * @author hugo_ale.chavarro
 */
public class AnalizadorNotas {

    private double[] notas;

    public AnalizadorNotas(double[] notas) {
        this.notas = notas;
    }

    public int contarAprobados() {
        int contador = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 3.0) {
                contador++;
            }
        }
        return contador;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composision;

/**
 *
 * @author Aprendiz
 */
public class poligono {
    protected String nombre;
    protected punto[] puntos;
    protected int numPuntos;

    public poligono(String nombre) {
        this.nombre = nombre;
        puntos = new punto[10];
        numPuntos = 0;
    }

    public void agregarPunto(punto p) {
        puntos[numPuntos] = p;
        numPuntos++;
    }
}


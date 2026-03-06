/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package composision;

/**
 *
 * @author Aprendiz
 */
public class Composision {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    // Recta
// Recta
punto p1 = new punto(2, 3);
punto p2 = new punto(6, 7);
recta r = new recta(p1, p2);

double pendiente = r.calcularPendiente();
double longitud = r.calcularLongitud();

System.out.println("Pendiente: " + pendiente);
System.out.println("Longitud: " + longitud);

// Poligono
poligono poli = new poligono("Triangulo");
poli.agregarPunto(new punto(1, 1));
poli.agregarPunto(new punto(4, 1));
poli.agregarPunto(new punto(2, 5));

System.out.println("Poligono: " + poli.nombre);
System.out.println("Numero de puntos: " + poli.numPuntos);
    }
}

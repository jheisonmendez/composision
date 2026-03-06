/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composision;

/**
 *
 * @author Aprendiz
 */
public class recta {
    protected punto p1;
    protected punto p2;

    public recta(punto p1, punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public double calcularPendiente() {
        return (p2.y - p1.y) / (p2.x - p1.x);
    }

    public double calcularLongitud() {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));
    }
}

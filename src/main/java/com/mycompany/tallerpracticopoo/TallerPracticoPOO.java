/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tallerpracticopoo;

/**
 *
 * @author casta
 */
public class TallerPracticoPOO {
    public static void main(String[] args) {
        Punto p1 = new Punto(2, 3);
        Punto p2 = new Punto(5, 7);
        Linea l1 = new Linea(p1, p2);

        Circulo c1 = new Circulo(p1, 4);
        Rectangulo r1 = new Rectangulo(p1, 10, 5);
        Cuadrado q1 = new Cuadrado(p2, 6);
        Punto3D p3d = new Punto3D(1, 2, 3);

        System.out.println("--- Punto ---");
        p1.imprimir();
        System.out.println("--- Linea ---");
        l1.imprimir();
        System.out.println("--- Circulo ---");
        c1.imprimir();
        System.out.println("--- Rectangulo ---");
        r1.imprimir();
        System.out.println("--- Cuadrado ---");
        q1.imprimir();
        System.out.println("--- Punto3D ---");
        p3d.imprimir();
    }
}

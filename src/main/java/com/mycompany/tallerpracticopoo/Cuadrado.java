/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpracticopoo;

/**
 *
 * @author casta
 */
public class Cuadrado extends Rectangulo {
    
    public Cuadrado(Punto esquina, int lado) {
        super(esquina, lado, lado);
    }
    
    public void imprimir() {
        System.out.print("Esquina: ");
        esquina.imprimir();
        System.out.println("Lado: " + getLado1());
    }
}

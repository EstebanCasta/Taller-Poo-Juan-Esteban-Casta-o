/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpracticopoo;

/**
 *
 * @author casta
 */
public class Rectangulo {
    public Punto esquina;
    private int lado1;
    private int lado2;

    public Rectangulo(Punto esquina, int lado1, int lado2) {
        this.esquina = esquina;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    
    public int getLado1(){
        return lado1;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquina.imprimir();
        System.out.println("Lado #1: " + lado1 + "; Lado #2: " + lado2);
    }
}

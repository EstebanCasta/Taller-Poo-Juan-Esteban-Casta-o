/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerpracticopoo;

/**
 *
 * @author casta
 */
public class Punto3D extends Punto{

    private int z;
    
    

    public Punto3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }
        
    public int getZ(){
        return z;
    }
    
    public void imprimir(){
        System.out.println("x=" + getX() + "; y=" + getY() + "; z=" + z);
    }
}
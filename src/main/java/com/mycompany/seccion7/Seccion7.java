/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seccion7;

/**
 *
 * @author M. Tovar
 */
public class Seccion7 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
         Animal animal1 = new Animal();
        Animal animal2 = new Animal(75, 5, 3);

        System.out.println("El animal 1 tiene una velocidad de " + animal1.getSpeed());
        System.out.println("El animal 2 tiene una velocidad de " + animal2.getSpeed());
    }
}
    

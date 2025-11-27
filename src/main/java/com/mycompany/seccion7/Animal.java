/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seccion7;

/**
 *
 * @author M. Tovar
 */
public class Animal {
    
    int weight, height;
    double speed;
    
     Animal() {
        weight = 50;
        height = 4;
        speed = 2;
    }
    
     Animal(int w, int h, int s) {
        weight = w;
        height = h;  
        speed = s;  
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
     
    
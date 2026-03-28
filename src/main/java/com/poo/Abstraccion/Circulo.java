package com.poo.Abstraccion;
public class Circulo extends Figura {

    private double radio;

    public Circulo(String Nombre, double radio) {
        super(Nombre);
        this.radio = radio;
    }

    @Override 
    public double CalcularArea(){
        return Math.PI * Math.pow(radio, 2);


    }

}
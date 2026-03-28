package com.poo.Abstraccion;

import com.poo.Abstraccion.Circulo;
import com.poo.Abstraccion.Figura;

public class Main {

    public static void main(String[] args) {
        Figura circulo = new Circulo("Circulo", 5);
        Figura rectangulo = new Rectangulo("Rectangulo", 4, 6);
        circulo.MostrarInformacion();
        rectangulo.MostrarInformacion();

    }

}

package org.example;

import org.example.centro_deporte.manager.CentroDeporte;

public class Main {
    public static void main(String[] args) {
        CentroDeporte deporte = new CentroDeporte();
        deporte.crearDeporte("Nuevo ");
        System.out.println(deporte.obtenerDeportes());
    }
}
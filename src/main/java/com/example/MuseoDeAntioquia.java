package com.example;

public class MuseoDeAntioquia implements EspacioCultural {
    @Override
    public void mostrarHorario() {
        System.out.println("Horario: 10:00 AM - 5:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Documento original y pago de boleta";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Recorriendo la sala de Fernando Botero...");
    }
}


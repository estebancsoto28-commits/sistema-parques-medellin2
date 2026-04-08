package com.example;

public class ParqueExplora implements EspacioCultural {
    @Override
    public void mostrarHorario() {
        System.out.println("Horario: 8:30 AM - 5:00 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Boleta pagada o servicios públicos (estrato 1, 2 o 3)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Interactuando con el Acuario...");
    }
}


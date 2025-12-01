package modelo;

import java.time.LocalDate;

public class Medicion {
    private LocalDate fecha;
    private int hora;
    private float valor;

    public Medicion(LocalDate fecha, int hora, float valor) {
        this.fecha = fecha;
        this.hora = hora;
        this.valor = valor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getHora() {
        return hora;
    }

    public float getValor() {
        return valor;
    }
}

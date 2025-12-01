package modelo;

import java.util.ArrayList;
import java.util.List;

public class Vivero {
    private int id;
    private String nombre;
    private String direccion;
    private TipoCultivo tipoCultivo;
    private final List<Sensor> sensores;

    public Vivero(int id, String nombre, String direccion, TipoCultivo tipoCultivo) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipoCultivo = tipoCultivo;
        sensores = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public TipoCultivo getTipoCultivo() {
        return tipoCultivo;
    }

    public void addSensor(Sensor sensor) {
        sensores.add(sensor);
    }

    public void removeSensor(Sensor sensor) {
        sensores.remove(sensor);
    }

    public Sensor[] getSensores() {
        return sensores.toArray(new Sensor[0]);
    }
}

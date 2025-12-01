package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Sensor {
    private int id;
    private String marca;
    private Variable variable;
    private Vivero vivero;
    private ArrayList<Medicion> mediciones;

    public Sensor(int id, String marca, Variable variable) {
        this.id = id;
        this.marca = marca;
        this.variable = variable;
        vivero = null;
        mediciones = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public Variable getVariable() {
        return variable;
    }

    public void setVivero(Vivero vivero) {
        if (this.vivero != null) {
            this.vivero.removeSensor(this);
        }
        this.vivero = vivero;
        this.vivero.addSensor(this);
    }

    public Vivero getVivero() {
        return vivero;
    }

    public void addMedicion(Medicion medicion) {
        mediciones.add(medicion);
    }

    public Medicion getMedicionMinima() {
        if (mediciones.size() > 0) {
            Medicion medicionMin = mediciones.get(0);
            for (Medicion medicion : mediciones) {
                if (medicion.getValor() < medicionMin.getValor()) {
                    medicionMin = medicion;
                }
            }
            return medicionMin;
        }
        return null;
    }

    public float getMedicionPromedioEntre(LocalDate inicio, LocalDate fin) {
        float suma=0;
        int nroMediciones=0;
        for (Medicion medicion : mediciones) {
            if (!medicion.getFecha().isBefore(inicio) && !medicion.getFecha().isAfter(fin)) {
                suma += medicion.getValor();
                nroMediciones++;
            }
        }
        if (nroMediciones != 0) {
            return suma/nroMediciones;
        }
        return 0;
    }
}

package controlador;

import modelo.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;

public class ControladorAgricultura {
    private static ControladorAgricultura instance=null;
    private final ArrayList<Vivero> viveros;
    private final ArrayList<Sensor> sensores;

    private ControladorAgricultura() {
        viveros = new ArrayList<>();
        sensores = new ArrayList<>();
    }

    public static ControladorAgricultura getInstance() {
        if (instance == null)
            instance = new ControladorAgricultura();
        return instance;
    }

    public void readViverosYSensores() throws FileNotFoundException, AgriculturaException {
        // Lee viveros
        int id,idVivero;
        String nombre,direccion;
        TipoCultivo tipoCultivo;
        Variable variableMedida;
        Optional<Vivero> viveroOptional;
        Sensor sensor;

        clearDatos();
        Scanner scanViveros = new Scanner(new File("Viveros.txt"));
        scanViveros.useDelimiter("\r\n|-");
        while (scanViveros.hasNext()) {
            id = scanViveros.nextInt();
            nombre = scanViveros.next();
            direccion = scanViveros.next();
            tipoCultivo = TipoCultivo.valueOf(scanViveros.next().toUpperCase());
            viveros.add(new Vivero(id, nombre, direccion,tipoCultivo));
        }
        scanViveros.close();

        // Lee sensores
        Scanner scanSensores = new Scanner(new File("Sensores.txt"));
        scanSensores.useDelimiter("\r\n|;");
        scanSensores.useLocale(Locale.US);
        while (scanSensores.hasNext()) {
            id = scanSensores.nextInt();
            nombre = scanSensores.next();
            variableMedida = Variable.valueOf(scanSensores.next());
            idVivero = scanSensores.nextInt();
            sensor = new Sensor(id, nombre, variableMedida);

            viveroOptional = findVivero(idVivero);
            if (viveroOptional.isPresent()) {
                sensor.setVivero(viveroOptional.get());
                sensores.add(sensor);
                // Lee y agrega datos de las mediciones
                String valorStr = scanSensores.next();
                while (!valorStr.equals("*")) {
                    float valor = Float.parseFloat(valorStr);
                    LocalDate fecha = LocalDate.parse(scanSensores.next());
                    int hora = scanSensores.nextInt();
                    sensor.addMedicion(new Medicion(fecha,hora,valor));
                    valorStr = scanSensores.next();
                }
            } else {
                throw new AgriculturaException("Se ha recuperado id de un viveroOptional inexistente");
            }
        }
        scanSensores.close();
    }

    public void creaVivero(int id, String nombre, String direccion, TipoCultivo tipoCultivo) throws AgriculturaException {
        Optional<Vivero> viveroOptional = findVivero(id);
        if (viveroOptional.isEmpty()) {
            viveros.add(new Vivero(id,nombre,direccion,tipoCultivo));
        } else {
            throw new AgriculturaException("Ya existe viveroOptional con el id dado");
        }
    }

    public void creaSensor(int idSensor, String marca, Variable variable, int idVivero) throws AgriculturaException {
        Optional<Sensor> sensorOptional = findSensor(idSensor);
        if (sensorOptional.isEmpty()) {
            Optional<Vivero> vivero = findVivero(idVivero);
            if (vivero.isPresent()) {
                Sensor nvoSensor = new Sensor(idSensor, marca, variable);
                nvoSensor.setVivero(vivero.get());
                sensores.add(nvoSensor);
            } else {
                throw new AgriculturaException("No existe un vivero con el id dado");
            }
        } else {
            throw new AgriculturaException("Ya existe sensor con el id dado");
        }
    }

    public void moveSensorToVivero(int idSensor, int idVivero) throws AgriculturaException {
        Optional<Sensor> sensorOptional = findSensor(idSensor);
        Optional<Vivero> viveroOptional = findVivero(idVivero);
        if (sensorOptional.isPresent() && viveroOptional.isPresent()) {
            sensorOptional.get().setVivero(viveroOptional.get());
        } else {
            throw new AgriculturaException("No existe vivero y/o sensor con el id dado");
        }
    }

    public String[] listViveros() {
        String[] datosListado = new String[viveros.size()];
        Vivero vivero;
        for (int i=0; i< viveros.size(); i++) {
            vivero = viveros.get(i);
            datosListado[i] = vivero.getId() + ", " + vivero.getNombre() + ", " + vivero.getDireccion() +
                    ", " + vivero.getTipoCultivo().toString().toLowerCase() + ", " + vivero.getSensores().length;
        }
        return datosListado;
    }

    public String[][] tableViveros() {
        String[] datosLista = listViveros();
        if (datosLista.length > 0) {
            String[][] datosTabla = new String[datosLista.length][datosLista[0].split(",").length];
            for (int i = 0; i < datosLista.length; i++) {
                datosTabla[i] = datosLista[i].split(",");
            }
            return datosTabla;
        } else {
            return new String[0][0];
        }
    }

    public String[][] tableSensores(LocalDate fechaInicio, LocalDate fechaFin){
        String [] dataSensores = listSensores(fechaInicio,fechaFin);
        String[][] datosTabla = new String[dataSensores.length][dataSensores[0].split(",").length];
        if(datosTabla.length > 0){
            for (int i = 0; i < datosTabla.length; i++) {
                datosTabla[i] = dataSensores[i].split(",");
            }
            return datosTabla;
        }else{
            return new String[0][0];
        }
    }


    public String[] listSensores(LocalDate inicio, LocalDate fin) {
        String[] datosListado = new String[sensores.size()];
        Sensor sensor;
        for (int i=0; i< sensores.size(); i++) {
            sensor = sensores.get(i);
            datosListado[i] = sensor.getId() + ", " + sensor.getMarca() + ", " +
                    sensor.getVariable() + ", " + sensor.getMedicionPromedioEntre(inicio,fin) +
                    ", " + sensores.get(i).getVivero().getNombre();
        }
        return datosListado;
    }


    public String[] listMedicionesMinimasVivero(int idVivero) throws AgriculturaException {
        Optional<Vivero> viveroOptional = findVivero(idVivero);
        if (viveroOptional.isPresent()) {
            Sensor[] sensoresVivero = viveroOptional.get().getSensores();
            String[] datosListado = new String[sensoresVivero.length + 2];
            datosListado[0] = viveroOptional.get().getNombre();
            datosListado[1] = viveroOptional.get().getDireccion();
            int k = 2;
            for (Sensor sensor : sensoresVivero) {
                Medicion medicionMin = sensor.getMedicionMinima();
                if (medicionMin != null) {
                    datosListado[k] = sensor.getId() + ", " + sensor.getVariable() + ", " +
                            medicionMin.getValor() + ", " + medicionMin.getFecha() + ", " + medicionMin.getHora();
                } else {
                    datosListado[k] = sensor.getId() + ", " + sensor.getVariable() + ", N/A, N/A, N/A";
                }
                k++;
            }
            return datosListado;
        } else {
            throw new AgriculturaException("No existe viveroOptional con el id dado");
        }
    }

    private void clearDatos() {
        sensores.clear();
        viveros.clear();
    }

    private Optional<Vivero> findVivero(int id) {
        return viveros.stream().filter(vivero -> vivero.getId()==id).findFirst();
    }

    private Optional<Sensor> findSensor(int id) {
        return sensores.stream().filter(sensor -> sensor.getId()==id).findFirst();
    }
}

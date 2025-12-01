package vista;

import controlador.ControladorAgricultura;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner scan;

    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        scan = new Scanner(System.in);
        scan.useDelimiter("[\r\n|\t]+");
        int opcion=0;
        do {
            System.out.println("\n\n\nMENU DE OPCIONES");
            System.out.println("1. Leer archivos");
            System.out.println("2. Mover sensor");
            System.out.println("3. Listar viveros");
            System.out.println("4. Listar sensores");
            System.out.println("5. Listar mediciones de un vivero");
            System.out.println("6. Salir");
            System.out.print("\tIngrese opcion: ");
            try {
                opcion = scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Dato no valido");
                scan.next();
                continue;
            }
            switch(opcion) {
                case 1 -> {
                    try {
                        ControladorAgricultura.getInstance().readViverosYSensores();
                    } catch (Exception e) {
                        System.out.println("Error! " + e.getMessage());
                    }
                }
                case 2 -> mueveSensor();
                case 3 -> listaViveros();
                case 4 -> listaSensores();
                case 5 -> listaMedicionesMinVivero();
                case 6 -> System.out.println("\n¡¡Finaliza ejecucion!!");
                default -> System.out.println("\nOpcion erronea");
            }
        } while (opcion != 6);
        scan.close();
    }

    private static void mueveSensor() {
        System.out.println("\nMoviendo sensor...");
        try {
            System.out.print("Id sensor: ");
            int idSensor = scan.nextInt();
            System.out.print("Id vivero: ");
            int idVivero = scan.nextInt();
            try {
                ControladorAgricultura.getInstance().moveSensorToVivero(idSensor,idVivero);
            } catch (Exception e) {
                System.out.println("No existe sensor o vivero con el codigo dado");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nNumero no valido");
            scan.next();
        }
    }

    private static void listaViveros(){
        System.out.println("\nLISTADO DE VIVEROS");
        String[] datosViveros = ControladorAgricultura.getInstance().listViveros();
        if (datosViveros.length > 0) {
            System.out.println("Por cada vivero se presenta..." +
                    "\nId, nombre, direccion, tipo cultivo, numero sensores");
            for (String dato : datosViveros) {
                System.out.println(dato);
            }
        } else {
            System.out.println("\nNo existen datos de viveros");
        }
    }

    private static void listaSensores() {
        System.out.println("\nLISTADO DE SENSORES");
        System.out.print("\nfecha inicio periodo (aaaa-mm-dd): ");
        String fechaIniStr = scan.next();
        try {
            LocalDate fechaIni = LocalDate.parse(fechaIniStr);
            System.out.print("\nfecha final periodo (aaaa-mm-dd): ");
            String fechaFinStr = scan.next();
            LocalDate fechaFin = LocalDate.parse(fechaFinStr);
            String[] datosSensores = ControladorAgricultura.getInstance()
                    .listSensores(fechaIni, fechaFin);
            if (datosSensores.length > 0) {
                System.out.println("Por cada sensor se presenta..." +
                        "\nId, marca, variable, valor promedio mediciones, nombre vivero");
                for (String dato : datosSensores) {
                    System.out.println(dato);
                }
            } else {
                System.out.println("\nNo existen mediciones de sensores para el periodo");
            }
        } catch (DateTimeParseException e) {
            System.out.println("\nFecha no valida");
        }
    }

    private static void listaMedicionesMinVivero() {
        System.out.println("\nLISTADO DE MEDICIONES MINIMAS DE UN VIVERO");
        System.out.print("\nId vivero: ");
        try {
            int idVivero = scan.nextInt();
            String[] datosVivero = ControladorAgricultura.getInstance().listMedicionesMinimasVivero(idVivero);
            if (datosVivero.length > 2) {
                System.out.println("\nNombre vivero: " + datosVivero[0]);
                System.out.println("Direccion vivero: " + datosVivero[1]);
                System.out.println("Por cada sensor se presenta..." +
                        "\nId, variable, valor minimo, fecha minimo, hora minimo");
                for (int i=2; i< datosVivero.length; i++) {
                    System.out.println(datosVivero[i]);
                }
            } else {
                System.out.println("\nNo existen datos asociados al vivero");
            }
        } catch (InputMismatchException e) {
            System.out.println("\nNumero no valido");
            scan.next();
        } catch (Exception e) {
            System.out.println("No existe vivero");
        }
    }
}

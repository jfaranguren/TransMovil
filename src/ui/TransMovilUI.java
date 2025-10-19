package ui;

import java.util.Scanner;

import model.TransMovilController;

public class TransMovilUI {

    private Scanner input;
    private TransMovilController control;

    public TransMovilUI() {
        input = new Scanner(System.in);
        control = new TransMovilController();
    }

    public static void main(String[] args) {
        TransMovilUI ui = new TransMovilUI();
        ui.menu();
    }

    /**
     * Descripcion: Presenta el menu principal de opciones al usuario
     */
    public void menu() {

        System.out.println("Bienvenido a TransMovil");
        int option;
        do {

            System.out.println("=== TransMovil - Menu Principal ===");
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Registrar cada tipo de vehiculo en la flota.");
            System.out.println("2. Consultar la informacion de un vehiculo registrado en la flota.");
            System.out.println("3. Simular la aceleración o frenado de un vehiculo.");
            System.out.println("4. Cargar batería de un vehiculo electrico.");
            System.out.println("5. Consultar el numero de motocicletas y automoviles registrados.");
            System.out.println("6. Consultar el numero de vehiculos electricos registrados.");
            System.out.println("7. Consultar el numero de vehiculos dado un valor de autonomia.");
            System.out.println("0. Salir.");
            option = input.nextInt();
            switch (option) {
                case 1:
                    registerVehicles();
                    break;
                case 2:
                    consultVehicle();
                    break;
                case 3:
                    simulateAccelerateBrake();
                    break;
                case 4:
                    chargeElectricVehicle();
                    break;
                case 5:
                    showMotorcyclesAndAutomobilesCount();
                    break;
                case 6:
                    showElectricVehiclesCount();
                    break;
                case 7:
                    showVehicleCountByAutonomy();
                    break;
                case 0:
                    System.out.println("Gracias por usar nuestros servicios.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
            System.out.println();
        } while (option != 0);
    }

    /**
     * Descripcion: Permite registrar vehiculos en el sistema
     */
    public void registerVehicles() {

        System.out.println("\nRegistro de Vehiculos:");
        int vehiculeOption;
        do {

            System.out.println("\nSeleccione el tipo de vehiculo:");
            System.out.println("1 - Automovil");
            System.out.println("2 - Motocicleta");
            System.out.println("3 - Camion");
            System.out.print("Seleccione el tipo (1-3): ");
            vehiculeOption = input.nextInt();

            if (vehiculeOption < 1 || vehiculeOption > 3) {
                System.out.println("\nDigite una opcion valida.");
            }

        } while (vehiculeOption < 1 || vehiculeOption > 3);

        int brand;
        int brandNumber = control.calculateNumberOfBrandS();

        do {
            System.out.println("\nMarcas registradas en el sistema:\n");
            System.out.println(control.brandList());
            System.out.print("Seleccione la marca: ");
            brand = input.nextInt();

            if (brand < 1 || brand > brandNumber) {
                System.out.println("\nDigite una opcion valida.");
            }

        } while (brand < 1 || brand > brandNumber);

        // Se pide lo comun a todos los vehiculos

        switch (vehiculeOption) {
            case 1:
                // Se pide lo especifico para el automovil
                break;
            case 2:
                // Se pide lo especifico para la motocicleta
                break;
            case 3:
                // Se pide lo especifico para el camion
                break;
            default:
                System.out.println("Selección inválida.");
                break;
        }

    }

    /**
     * Descripcion: Permite consultar la informacion de un vehiculo
     */
    public void consultVehicle() {

    }

    /**
     * Descripcion: Permite simular la aceleracion o freno de un vehiculo
     */
    public void simulateAccelerateBrake() {

    }

    /**
     * Descripcion: Permite cargar un vehiculo electrico
     */
    public void chargeElectricVehicle() {

    }

    /**
     * Descripcion: Permite consultar el numero de motocicletas y automobiles registrados en el sistema
     */
    public void showMotorcyclesAndAutomobilesCount() {

    }

    /**
     * Descripcion: Permite consultar el numero de vehiculos electricos registrados en el sistema
     */
    public void showElectricVehiclesCount() {

    }

    /**
     * Descripcion: Permite consultar los vehiculos registrados en el sistema que cuentan 
     * con un valor mayor o igual de autonomia
     */
    public void showVehicleCountByAutonomy() {

    }

}
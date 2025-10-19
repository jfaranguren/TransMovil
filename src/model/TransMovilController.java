package model;

import java.util.ArrayList;

public class TransMovilController {

    private ArrayList<Vehicule> vehicules;

    public TransMovilController() {

        vehicules = new ArrayList<Vehicule>();
        loadTestVehicules();

    }

    /**
     * Descripcion: Permite cargar algunos vehiculos en el sistema apenas se ejecuta
     * el programa
     * pre: El ArrayList de Vehiculo debe estar inicializado
     * pos: El ArrayList de Vehiculo queda con al menos un elemento de cada subtipo
     * de Vehiculo registrado
     */
    public void loadTestVehicules() {

        //Agregar aca un objeto de cada subtipo de Vehiculo para poder hacer pruebas de las funcionalidades

    }

    /**
     * Descripcion: Genera el listado de marcas registradas en el sistema
     * 
     * @return String, el listado de marcas registradas
     */
    public String brandList() {

        String list = "";

        for (int i = 0; i < Brand.values().length; i++) {

            list += (i + 1) + ". " + Brand.values()[i] + "\n";
        }

        return list;

    }

    /**
     * Descripcion: Calcula la marca de vehiculo a partir de la seleccion del
     * usuario
     * 
     * @param option int, codigo de marca seleccionado por el usuario
     * @return Brand, la marca calculada
     */
    public Brand calculateBrand(int option) {

        Brand myBrand = null;

        if ((option - 1) >= 0 && (option - 1) < Brand.values().length) {

            myBrand = Brand.values()[option - 1];
        }

        return myBrand;
    }

    /**
     * Descripcion: Calcula la cantidad de marcas de vehiculo registradas en el
     * sistema
     *
     * @return int, la cantidad de marcas registradas
     */
    public int calculateNumberOfBrandS() {

        return Brand.values().length;
    }

}
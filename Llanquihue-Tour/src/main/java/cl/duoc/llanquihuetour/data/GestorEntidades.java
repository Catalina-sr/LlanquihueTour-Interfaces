package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private final List<Registrable> listaEntidades = new ArrayList<>();

    public void crearEntidades() {

        listaEntidades.clear();

        // EMPLEADOS

        Direccion direccionEmpleado1 = new Direccion("Los Alerces", 150, "Puerto Varas", "Los Lagos");
        Empleado empleado1 = new Empleado("Catalina Soto Repol", LocalDate.of(1999, 4, 29), "20.164.137-3",
                direccionEmpleado1, 6, "Programadora");

        Direccion direccionEmpleado2 = new Direccion("Los Notros", 245, "Llanquihue", "Los Lagos");
        Empleado empleado2 = new Empleado("Francisca Morales Díaz", LocalDate.of(1998, 7, 15), "19.876.543-2",
                direccionEmpleado2, 7, "Administrativa");

        Direccion direccionEmpleado3 = new Direccion("Los Copihues", 320, "Puerto Montt", "Los Lagos");
        Empleado empleado3 = new Empleado("Sebastián Rojas Pérez", LocalDate.of(1995, 2, 11), "18.765.432-1",
                direccionEmpleado3, 8, "Recepcionista");

        listaEntidades.add(empleado1);
        listaEntidades.add(empleado2);
        listaEntidades.add(empleado3);

        // CLIENTES

        Direccion direccionCliente1 = new Direccion("Avenida Grecia", 8215, "Peñalolén", "Metropolitana");
        Cliente cliente1 = new Cliente("Cristian Soto Repol", LocalDate.of(1990, 12, 25), "17.458.789-3", direccionCliente1,
                "+569 87456985", "cristian.sr@gmail.com", "Chileno", "+569 87456985", "Esposa");


        Direccion direccionCliente2 = new Direccion("Los Carrera", 450, "Puerto Varas", "Los Lagos");
        Cliente cliente2 = new Cliente("Valentina Pérez Muñoz", LocalDate.of(1997, 6, 18), "19.234.567-1", direccionCliente2,
                "+569 76543210", "valentina.pm@gmail.com", "Chilena", "+569 87654321", "Madre");

        Direccion direccionCliente3 = new Direccion("Avenida Alemania", 120, "Puerto Montt", "Los Lagos");
        Cliente cliente3 = new Cliente("Diego Fernández Silva", LocalDate.of(1992, 9, 3), "16.789.234-5", direccionCliente3,
                "+569 91234567", "diego.fs@gmail.com", "Chileno", "+569 98765432", "Hermano");

        listaEntidades.add(cliente1);
        listaEntidades.add(cliente2);
        listaEntidades.add(cliente3);

        //GUIAS TURISTICOS

        Direccion direccionGuia1 = new Direccion("San Francisco", 325, "Llanquihue", "Los Lagos");
        GuiaTuristico guia1 = new GuiaTuristico("Matías Ferreira Osorio", LocalDate.of(1989, 11, 10), "17.456.876-6",
                direccionGuia1, 48, "Español, Inglés y Francés", "Turismo de naturaleza");

        Direccion direccionGuia2 = new Direccion("Los Lagos", 210, "Puerto Varas", "Los Lagos");
        GuiaTuristico guia2 = new GuiaTuristico("Daniela Castro Ruiz", LocalDate.of(1994, 5, 22), "18.345.678-9",
                direccionGuia2, 49, "Español e Inglés", "Turismo cultural");

        Direccion direccionGuia3 = new Direccion("O'Higgins", 180, "Frutillar", "Los Lagos");
        GuiaTuristico guia3 = new GuiaTuristico("Felipe Vargas Soto", LocalDate.of(1991, 8, 14), "17.987.654-3",
                direccionGuia3, 50, "Español y Alemán", "Turismo aventura");

        listaEntidades.add(guia1);
        listaEntidades.add(guia2);
        listaEntidades.add(guia3);

        // OPERADORES

        Direccion direccionOperador1 = new Direccion("Colón", 450, "Llanquihue", "Los Lagos");
        Operador operador1 = new Operador("Javiera Vega Peña", LocalDate.of(1999, 9, 18), "20.145.789-8",
                direccionOperador1, 96, "Transportes Lagos del Sur", "Traslado de turistas");

        Direccion direccionOperador2 = new Direccion("San Martín", 520, "Puerto Varas", "Los Lagos");
        Operador operador2 = new Operador("Andrés Muñoz Díaz", LocalDate.of(1987, 3, 12), "16.543.210-8",
                direccionOperador2, 97, "Sur Turismo", "Excursiones y transporte");

        Direccion direccionOperador3 = new Direccion("Arturo Prat", 310, "Puerto Montt", "Los Lagos");
        Operador operador3 = new Operador("Camila Torres Rivas", LocalDate.of(1993, 10, 27), "18.654.321-7",
                direccionOperador3, 98, "Lagos Travel", "Organización de actividades turísticas");

        listaEntidades.add(operador1);
        listaEntidades.add(operador2);
        listaEntidades.add(operador3);

        // VEHICULOS

        Vehiculo vehiculo1 = new Vehiculo("KLPR-25", "Mercedes-Benz", "Sprinter", 15);
        Vehiculo vehiculo2 = new Vehiculo("JHGT-48", "Hyundai", "H-1", 8);
        Vehiculo vehiculo3 = new Vehiculo("BCDF-63", "Toyota", "Hiace", 12);

        listaEntidades.add(vehiculo1);
        listaEntidades.add(vehiculo2);
        listaEntidades.add(vehiculo3);


    }

    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(0,entidad);
    }

    public List<Registrable> getListaEntidades() {
        return listaEntidades;
    }

}

package app;

import model.Direccion;
import model.Empleado;
import model.Persona;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN: LLANQUIHUE TOUR ===\n");

        // 1. Creación de direcciones (Composición)
        Direccion dir1 = new Direccion("Av. Costanera", 1024, "Llanquihue");
        Direccion dir2 = new Direccion("Los Pinos", 55, "Puerto Varas");
        Direccion dir3 = new Direccion("San Martín", 300, "Frutillar");

        // 2. Creación de objetos instanciando las clases del modelo
        Persona cliente = new Persona("15.234.567-8", "Carlos Pérez", dir1);
        Empleado guia = new Empleado("18.765.432-1", "Ana Silva", dir2, "Guía Turístico", 850000);
        Empleado operador = new Empleado("12.987.654-K", "Luis Gómez", dir3, "Operador de Logística", 900000);

        // 3. Mostrar los datos por consola usando toString()
        System.out.println("--- DATOS DEL CLIENTE ---");
        System.out.println(cliente.toString() + "\n");

        System.out.println(guia.toString());
        System.out.println(operador.toString());

        System.out.println("===========================================");
    }
}

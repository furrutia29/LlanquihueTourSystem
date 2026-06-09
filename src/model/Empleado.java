package model;

public class Empleado extends Persona {
    private String rol;
    private int sueldoBase;

    // Constructor (usa 'super' para llamar al constructor de la clase padre)
    public Empleado(String rut, String nombre, Direccion direccion, String rol, int sueldoBase) {
        super(rut, nombre, direccion);
        this.rol = rol;
        this.sueldoBase = sueldoBase;
    }

    // Getters y Setters
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public int getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(int sueldoBase) { this.sueldoBase = sueldoBase; }

    // Método toString (reutiliza el toString de Persona)
    @Override
    public String toString() {
        return "--- DATOS DEL EMPLEADO ---\n" +
                super.toString() + "\n" +
                "Rol: " + rol + " | Sueldo Base: $" + sueldoBase + "\n";
    }
}

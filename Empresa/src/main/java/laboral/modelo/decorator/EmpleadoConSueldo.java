package laboral.modelo.decorator;

import laboral.modelo.clases.Empleado;

public class EmpleadoConSueldo extends EmpleadoDecorator {
    private double sueldo;

    public EmpleadoConSueldo(Empleado empleado, double sueldo) {
        super(empleado);
        this.sueldo = sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public String getDni() {
        return ((Empleado) empleado).getDni();
    }

    public String getNombre() {
        return ((Empleado) empleado).getNombre();
    }

    public char getSexo() {
        return ((Empleado) empleado).getSexo();
    }

    public int getCategoria() {
        return ((Empleado) empleado).getCategoria();
    }

    public int getAnyos() {
        return ((Empleado) empleado).getAnyos();
    }

    @Override
    public void Imprime() {
        empleado.Imprime();
        System.out.println("Sueldo: " + sueldo);
    }
}

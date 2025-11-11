package laboral.modelo.clases;

import laboral.modelo.decorator.IEmpleado;
import laboral.modelo.excepciones.DatosNoCorrectosException;

public class Empleado extends Persona implements IEmpleado {

    private int categoria;
    public int anyos;

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        this.categoria = (categoria >= 1 && categoria <= 10) ? categoria : 1;
        this.anyos = (anyos >= 0) ? anyos : 0;
    }

    public Empleado(String nombre, String dni, char sexo) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    @Override
    public String getDni() {
        return this.dni;
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public char getSexo() {
        return this.sexo;
    }

    public int getAnyos() {
        return anyos;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public void incrAnyo() {
        this.anyos = this.anyos + 1;
    }

    @Override
    public void Imprime() {
        System.out.println("Nombre: " + nombre
                + ", DNI: " + dni
                + ", Sexo: " + sexo
                + ", Categoría: " + categoria
                + ", Años: " + anyos);
    }
}

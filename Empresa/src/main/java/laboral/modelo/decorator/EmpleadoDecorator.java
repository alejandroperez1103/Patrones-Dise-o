package laboral.modelo.decorator;

public abstract class EmpleadoDecorator implements IEmpleado {
    protected IEmpleado empleado;

    public EmpleadoDecorator(IEmpleado empleado) {
        this.empleado = empleado;
    }

    @Override
    public void Imprime() {
        empleado.Imprime();
    }

    public IEmpleado getEmpleado() {
        return empleado;
    }
}

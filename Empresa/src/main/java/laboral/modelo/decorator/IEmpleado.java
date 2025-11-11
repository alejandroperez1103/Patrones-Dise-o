package laboral.modelo.decorator;

public interface IEmpleado {
    void Imprime();

    String getNombre();
    String getDni();
    char getSexo();
    int getCategoria();
    int getAnyos();
}

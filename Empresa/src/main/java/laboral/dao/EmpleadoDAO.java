package laboral.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import laboral.conexion.Conexion;
import laboral.modelo.clases.Empleado;
import laboral.modelo.clases.Nomina;
import laboral.modelo.excepciones.DatosNoCorrectosException;

public class EmpleadoDAO {

    public List<Empleado> informacionTodosEmpleados() {
        List<Empleado> listaEmpleado = new ArrayList<>();
        String sql = "SELECT * FROM empleados";

        Connection conn = Conexion.getConnection(); // Conexión Singleton
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String dni = rs.getString("dni");
                char sexo = rs.getString("sexo").charAt(0);
                int categoria = rs.getInt("categoria");
                int anyos = rs.getInt("anyos"); // columna correcta en DB

                listaEmpleado.add(new Empleado(nombre, dni, sexo, categoria, anyos));
            }

        } catch (SQLException | DatosNoCorrectosException e) {
            throw new RuntimeException("Error al obtener todos los empleados", e);
        }

        return listaEmpleado;
    }

    public double salarioPersona(String dni) {
        double salario = 0;
        String sql = "SELECT sueldo FROM nominas WHERE dni = ?";

        Connection conn = Conexion.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    salario = rs.getDouble("sueldo");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener el salario del empleado con DNI: " + dni, e);
        }

        return salario;
    }

    public Empleado empleadoPorDni(String dni) {
        Empleado emp = null;
        String sql = "SELECT * FROM empleados WHERE dni = ?";

        Connection conn = Conexion.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    char sexo = rs.getString("sexo").charAt(0);
                    int categoria = rs.getInt("categoria");
                    int anyos = rs.getInt("anyos");

                    emp = new Empleado(nombre, dni, sexo, categoria, anyos);
                }
            }

        } catch (SQLException | DatosNoCorrectosException e) {
            throw new RuntimeException("Error al obtener el empleado con DNI: " + dni, e);
        }

        return emp;
    }

    public int actualizarEmpleado(Empleado empleado) {
        int numActualizaciones = 0;
        String sql = "UPDATE empleados SET nombre = ?, sexo = ?, categoria = ?, anyos = ? WHERE dni = ?";

        Connection conn = Conexion.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, String.valueOf(empleado.getSexo()));
            pstmt.setInt(3, empleado.getCategoria());
            pstmt.setInt(4, empleado.getAnyos());
            pstmt.setString(5, empleado.getDni());

            numActualizaciones = pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el empleado con DNI: " + empleado.getDni(), e);
        }

        actualizarSueldoEmpleado(empleado.getDni());
        return numActualizaciones;
    }

    public int actualizarSueldoEmpleado(String dni) {
        int numActualizaciones = 0;

        Connection conn = Conexion.getConnection();
        try {
            Empleado emp = null;
            String sqlSelect = "SELECT * FROM empleados WHERE dni = ?";

            try (PreparedStatement pstmtSelect = conn.prepareStatement(sqlSelect)) {
                pstmtSelect.setString(1, dni);
                try (ResultSet rs = pstmtSelect.executeQuery()) {
                    if (rs.next()) {
                        String nombre = rs.getString("nombre");
                        String dniEmp = rs.getString("dni");
                        char sexo = rs.getString("sexo").charAt(0);
                        int categoria = rs.getInt("categoria");
                        int anyos = rs.getInt("anyos");

                        emp = new Empleado(nombre, dniEmp, sexo, categoria, anyos);
                    }
                }
            }

            if (emp != null) {
                Nomina nomina = new Nomina();
                int sueldo = nomina.Sueldo(emp);

                String sqlUpdate = "UPDATE nominas SET sueldo = ? WHERE dni = ?";
                try (PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdate)) {
                    pstmtUpdate.setInt(1, sueldo);
                    pstmtUpdate.setString(2, dni);
                    numActualizaciones = pstmtUpdate.executeUpdate();
                }
            }

        } catch (SQLException | DatosNoCorrectosException e) {
            throw new RuntimeException("Error al actualizar el sueldo del empleado con DNI: " + dni, e);
        }

        return numActualizaciones;
    }
}

package laboral.controlador;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import laboral.dao.EmpleadoDAO;
import laboral.modelo.decorator.EmpleadoConSueldo;
import laboral.modelo.decorator.IEmpleado;
import laboral.modelo.clases.Empleado;

@WebServlet(description = "Administra peticiones para la tabla empleados", urlPatterns = { "/empresa" })
public class NominaController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public NominaController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        switch (opcion) {

            case "mostrarEmpleado": {
                EmpleadoDAO empleadoDAO = new EmpleadoDAO();
                List<Empleado> lista = new ArrayList<>();

                lista = empleadoDAO.informacionTodosEmpleados();
                request.setAttribute("lista", lista);
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/mostrarTodosEmpleados.jsp");
                requestDispatcher.forward(request, response);

                break;
            }

            case "mostrarSalarioEmpleado": {
                try {
                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/mostrarSalarioEmpleado.jsp");
                    requestDispatcher.forward(request, response);
                } catch (Exception e) {
                    try {
                        mostrarError(response, e);
                    } catch (IOException ioEx) {
                        ioEx.printStackTrace();
                    }
                }
                break;
            }

            case "modificarUnEmpleados": {
                try {
                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/modificarUnEmpleados.jsp");
                    requestDispatcher.forward(request, response);
                } catch (Exception e) {
                    try {
                        mostrarError(response, e);
                    } catch (IOException ioEx) {
                        ioEx.printStackTrace();
                    }
                }
                break;
            }

            default:
                try {
                    mostrarError(response, new Exception("Opción GET no válida: " + opcion));
                } catch (IOException ioEx) {
                    ioEx.printStackTrace();
                }
                break;
        }

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcionFormulario");

        switch (opcion) {

            case "buscarSalario": {
                try {
                    String dni = request.getParameter("dni");
                    EmpleadoDAO empleadoDAO = new EmpleadoDAO();
                    double salario = empleadoDAO.salarioPersona(dni);

                    request.setAttribute("salario", salario);
                    request.setAttribute("dni", dni);

                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/mostrarSalarioEmpleado.jsp");
                    requestDispatcher.forward(request, response);

                } catch (Exception e) {
                    try {
                        mostrarError(response, e);
                    } catch (IOException ioEx) {
                        ioEx.printStackTrace();
                    }
                }
                break;
            }

            case "buscarEmpleado": {
                try {
                    String dni = request.getParameter("dni");
                    EmpleadoDAO empleadoDAO = new EmpleadoDAO();
                    Empleado emp = empleadoDAO.empleadoPorDni(dni);
                    double salario = empleadoDAO.salarioPersona(dni);
                    IEmpleado empDecorado = new EmpleadoConSueldo(emp, salario);

                    request.setAttribute("empleado", empDecorado);
                    request.setAttribute("dni", dni);

                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/modificarUnEmpleados.jsp");
                    requestDispatcher.forward(request, response);

                } catch (Exception e) {
                    try {
                        mostrarError(response, e);
                    } catch (IOException ioEx) {
                        ioEx.printStackTrace();
                    }
                }
                break;
            }

            case "modificarEmpleado": {
                try {
                    String dni = request.getParameter("dni");
                    EmpleadoDAO empleadoDAO = new EmpleadoDAO();
                    Empleado emp = empleadoDAO.empleadoPorDni(dni);

                    String nombre = request.getParameter("nombre");
                    String sexoString = request.getParameter("sexo");
                    String categoriaString = request.getParameter("categoria");
                    String anyosTrabajadosString = request.getParameter("anyosTrabajados");

                    if (nombre == null || nombre.isEmpty()) {
                        nombre = emp.getNombre();
                    }

                    char sexo = (sexoString == null || sexoString.isEmpty()) ? emp.getSexo() : sexoString.charAt(0);
                    int categoria = (categoriaString == null || categoriaString.isEmpty()) ? emp.getCategoria()
                            : Integer.parseInt(categoriaString);
                    int anyosTrabajados = (anyosTrabajadosString == null || anyosTrabajadosString.isEmpty()) ? emp.getAnyos()
                            : Integer.parseInt(anyosTrabajadosString);

                    Empleado empleadoEnviar = new Empleado(nombre, dni, sexo, categoria, anyosTrabajados);
                    empleadoDAO.actualizarEmpleado(empleadoEnviar);

                    request.setAttribute("empleadoEnviar", empleadoEnviar);

                    RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/modificarUnEmpleados.jsp");
                    requestDispatcher.forward(request, response);

                } catch (Exception e) {
                    try {
                        mostrarError(response, e);
                    } catch (IOException ioEx) {
                        ioEx.printStackTrace();
                    }
                }
                break;
            }

            default:
                try {
                    mostrarError(response, new Exception("Opción POST no válida: " + opcion));
                } catch (IOException ioEx) {
                    ioEx.printStackTrace();
                }
                break;
        }

    }

    private void mostrarError(HttpServletResponse response, Exception e) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><head><title>Error</title></head><body>");
            out.println("<h1>¡Ocurrió un error!</h1>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<pre>");
            e.printStackTrace(out);
            out.println("</pre>");
            out.println("</body></html>");
        }
    }

}

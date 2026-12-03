import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class AppGimnasio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero(sc, "Selecciona una opcion: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    registrarEspecialidad(sc);
                    break;
                case 2:
                    consultarEspecialidades();
                    break;
                case 3:
                    actualizarEspecialidad(sc);
                    break;
                case 4:
                    eliminarEspecialidad(sc);
                    break;
                case 5:
                    registrarInstructor(sc);
                    break;
                case 6:
                    consultarInstructores();
                    break;
                case 7:
                    actualizarInstructor(sc);
                    break;
                case 8:
                    eliminarInstructor(sc);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
            System.out.println();
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("--- ProyectoGimnasio ---");
        System.out.println("1. Registrar especialidad");
        System.out.println("2. Consultar especialidades");
        System.out.println("3. Actualizar especialidad");
        System.out.println("4. Eliminar especialidad");
        System.out.println("5. Registrar instructor");
        System.out.println("6. Consultar instructores con especialidad (JOIN)");
        System.out.println("7. Actualizar instructor");
        System.out.println("8. Eliminar instructor");
        System.out.println("0. Salir");
    }

    private static void registrarEspecialidad(Scanner sc) {
        int id = leerEntero(sc, "ID de la especialidad: ");
        String nombre = leerTexto(sc, "Nombre de la especialidad: ");

        String sql = "INSERT INTO ESPECIALIDAD (id_especialidad, nombre_especialidad) VALUES (?, ?)";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.executeUpdate();
            System.out.println("Especialidad registrada correctamente.");

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Ya existe una especialidad con ese ID.");
            } else {
                System.out.println("Error al registrar especialidad: " + e.getMessage());
            }
        }
    }

    private static void consultarEspecialidades() {
        String sql = "SELECT id_especialidad, nombre_especialidad FROM ESPECIALIDAD ORDER BY id_especialidad";

        try (Connection con = ConexionDB.obtenerConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Lista de especialidades:");
            boolean hayDatos = false;
            while (rs.next()) {
                hayDatos = true;
                System.out.println(
                    "ID: " + rs.getInt("id_especialidad") +
                    " | Especialidad: " + rs.getString("nombre_especialidad")
                );
            }
            if (!hayDatos) {
                System.out.println("No hay especialidades registradas.");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar especialidades: " + e.getMessage());
        }
    }

    private static void actualizarEspecialidad(Scanner sc) {
        consultarEspecialidades();
        System.out.println();

        int id = leerEntero(sc, "ID de la especialidad a actualizar: ");
        String nuevoNombre = leerTexto(sc, "Nuevo nombre de la especialidad: ");

        String sql = "UPDATE ESPECIALIDAD SET nombre_especialidad = ? WHERE id_especialidad = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Especialidad actualizada correctamente.");
            } else {
                System.out.println("No se encontro ninguna especialidad con ese ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar especialidad: " + e.getMessage());
        }
    }

    private static void eliminarEspecialidad(Scanner sc) {
        consultarEspecialidades();
        System.out.println();

        int id = leerEntero(sc, "ID de la especialidad a eliminar: ");
        String sql = "DELETE FROM ESPECIALIDAD WHERE id_especialidad = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Especialidad eliminada correctamente.");
            } else {
                System.out.println("No se encontro ninguna especialidad con ese ID.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                System.out.println("No se puede eliminar: hay instructores asignados a esta especialidad.");
            } else {
                System.out.println("Error al eliminar especialidad: " + e.getMessage());
            }
        }
    }

    private static void registrarInstructor(Scanner sc) {
        consultarEspecialidades();
        System.out.println();

        int id = leerEntero(sc, "ID del instructor: ");
        String nombre = leerTexto(sc, "Nombre del instructor: ");
        int idEsp = leerEntero(sc, "ID de la especialidad: ");

        String sql = "INSERT INTO INSTRUCTOR (id_instructor, nombre, id_especialidad) VALUES (?, ?, ?)";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setInt(3, idEsp);
            ps.executeUpdate();
            System.out.println("Instructor registrado correctamente.");

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Ya existe un instructor con ese ID.");
            } else if (e.getErrorCode() == 1452) {
                System.out.println("El ID de especialidad indicado no existe.");
            } else {
                System.out.println("Error al registrar instructor: " + e.getMessage());
            }
        }
    }

    private static void consultarInstructores() {
        String sql =
            "SELECT i.id_instructor, i.nombre, e.id_especialidad, e.nombre_especialidad " +
            "FROM INSTRUCTOR i " +
            "INNER JOIN ESPECIALIDAD e ON i.id_especialidad = e.id_especialidad " +
            "ORDER BY i.id_instructor";

        try (Connection con = ConexionDB.obtenerConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Instructores y su especialidad:");
            boolean hayDatos = false;
            while (rs.next()) {
                hayDatos = true;
                System.out.println(
                    "ID: " + rs.getInt("id_instructor") +
                    " | Nombre: " + rs.getString("nombre") +
                    " | Especialidad: " + rs.getString("nombre_especialidad") +
                    " (ID " + rs.getInt("id_especialidad") + ")"
                );
            }
            if (!hayDatos) {
                System.out.println("No hay instructores registrados.");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar instructores: " + e.getMessage());
        }
    }

    private static void actualizarInstructor(Scanner sc) {
        consultarInstructores();
        System.out.println();

        int id = leerEntero(sc, "ID del instructor a actualizar: ");
        String nuevoNombre = leerTexto(sc, "Nuevo nombre del instructor: ");

        System.out.println();
        consultarEspecialidades();
        int nuevaEsp = leerEntero(sc, "Nuevo ID de especialidad: ");

        String sql = "UPDATE INSTRUCTOR SET nombre = ?, id_especialidad = ? WHERE id_instructor = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoNombre);
            ps.setInt(2, nuevaEsp);
            ps.setInt(3, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Instructor actualizado correctamente.");
            } else {
                System.out.println("No se encontro ningun instructor con ese ID.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1452) {
                System.out.println("El ID de especialidad indicado no existe.");
            } else {
                System.out.println("Error al actualizar instructor: " + e.getMessage());
            }
        }
    }

    private static void eliminarInstructor(Scanner sc) {
        consultarInstructores();
        System.out.println();

        int id = leerEntero(sc, "ID del instructor a eliminar: ");
        String sql = "DELETE FROM INSTRUCTOR WHERE id_instructor = ?";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Instructor eliminado correctamente.");
            } else {
                System.out.println("No se encontro ningun instructor con ese ID.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                System.out.println("No se puede eliminar: este instructor tiene rutinas o maquinas asignadas.");
            } else {
                System.out.println("Error al eliminar instructor: " + e.getMessage());
            }
        }
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }

    private static String leerTexto(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El campo no puede estar vacio.");
        }
    }
}
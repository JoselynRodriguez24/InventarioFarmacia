import datos.MedicamentoDAO;
import modelo.Medicamento;
import java.sql.SQLException;
import java.util.List;

/**
 * Clase de prueba temporal, para verificar que la conexion
 * Modelo -> DAO -> MySQL funciona correctamente.
 * No forma parte de las capas oficiales del proyecto.
 */
public class Prueba {
    public static void main(String[] args) {
        MedicamentoDAO dao = new MedicamentoDAO();
        try {
            // 1. Agregar
            Medicamento m = new Medicamento(
                    "MED003", "Loratadina 10mg", "Antialérgico",
                    30, 1800.00, "10/08/2027"
            );
            dao.agregar(m);
            System.out.println("1) Agregado correctamente");

            // 2. Listar
            System.out.println("2) Lista completa:");
            for (Medicamento med : dao.listar()) {
                System.out.println("   " + med);
            }

            // 3. Buscar por ID
            Medicamento encontrado = dao.buscarPorId("MED003");
            System.out.println("3) Buscado por ID: " + encontrado);

            // 4. Actualizar
            encontrado.setCantidad(45);
            encontrado.setPrecio(1950.00);
            dao.actualizar(encontrado);
            System.out.println("4) Actualizado. Nuevo valor: " + dao.buscarPorId("MED003"));

            // 5. Eliminar
            dao.eliminar("MED003");
            System.out.println("5) Eliminado. ¿Sigue existiendo? " + dao.buscarPorId("MED003"));

        } catch (SQLException e) {
            System.out.println("Error de conexión o SQL: " + e.getMessage());
        }
    }
}
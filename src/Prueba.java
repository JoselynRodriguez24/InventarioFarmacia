/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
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
            Medicamento m = new Medicamento(
                    "MED002", "Ibuprofeno", "Antiinflamatorio",
                    30, 3.75, "20/06/2027"
            );

            dao.agregar(m);
            System.out.println("Medicamento agregado correctamente");

            List<Medicamento> lista = dao.listar();
            System.out.println("Medicamentos en la base de datos:");
            for (Medicamento med : lista) {
                System.out.println(med);
            }

        } catch (SQLException e) {
            System.out.println("Error de conexión o SQL: " + e.getMessage());
        }
    }
}
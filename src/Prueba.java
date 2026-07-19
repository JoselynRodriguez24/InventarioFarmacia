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

public class Prueba {

    public static void main(String[] args) {
        MedicamentoDAO dao = new MedicamentoDAO();

        try {
            // Crear un medicamento de prueba
            Medicamento m = new Medicamento(
                    "MED001", "Acetaminofén", "Analgésico",
                    50, 2.50, "15/03/2027"
            );

            // Guardarlo en la base de datos
            dao.agregar(m);
            System.out.println("Medicamento agregado correctamente");

            // Listar todos los medicamentos guardados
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
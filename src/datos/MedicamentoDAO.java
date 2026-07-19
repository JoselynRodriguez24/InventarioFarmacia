/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

/**
 *
 * @author HP
 */
import modelo.Medicamento;

import java.io.InputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Clase encargada de la conexión a la base de datos y las operaciones
 * CRUD (Crear, Leer, Actualizar, Eliminar) sobre la tabla medicamento.
 */
public class MedicamentoDAO {

    /**
     * Abre y devuelve una nueva conexión a la base de datos, leyendo
     * los datos desde el archivo db.properties (para no exponer la
     * contraseña directamente en el código).
     */
    private Connection conectar() throws SQLException {
        Properties props = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new SQLException("No se encontró el archivo db.properties");
            }
            props.load(input);
        } catch (IOException e) {
            throw new SQLException("Error al leer db.properties", e);
        }

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }

    /**
     * Agrega un nuevo medicamento a la base de datos.
     */
    public void agregar(Medicamento medicamento) throws SQLException {
        String sql = "INSERT INTO medicamento (codigo, nombre, categoria, cantidad, precio, fecha_vencimiento) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, medicamento.getCodigo());
            ps.setString(2, medicamento.getNombre());
            ps.setString(3, medicamento.getCategoria());
            ps.setInt(4, medicamento.getCantidad());
            ps.setDouble(5, medicamento.getPrecio());
            ps.setString(6, medicamento.getFechaVencimiento());
            ps.executeUpdate();
        }
    }

    /**
     * Devuelve la lista completa de medicamentos guardados en la base de datos.
     */
    public List<Medicamento> listar() throws SQLException {
        List<Medicamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM medicamento";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Medicamento m = new Medicamento(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio"),
                        rs.getString("fecha_vencimiento")
                );
                lista.add(m);
            }
        }
        return lista;
    }

    /**
     * Busca un medicamento por su código. Devuelve null si no existe.
     */
    public Medicamento buscarPorId(String codigo) throws SQLException {
        String sql = "SELECT * FROM medicamento WHERE codigo = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Medicamento(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("categoria"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio"),
                            rs.getString("fecha_vencimiento")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Actualiza los datos de un medicamento existente, identificado por su código.
     */
    public void actualizar(Medicamento medicamento) throws SQLException {
        String sql = "UPDATE medicamento SET nombre=?, categoria=?, cantidad=?, precio=?, fecha_vencimiento=? WHERE codigo=?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, medicamento.getNombre());
            ps.setString(2, medicamento.getCategoria());
            ps.setInt(3, medicamento.getCantidad());
            ps.setDouble(4, medicamento.getPrecio());
            ps.setString(5, medicamento.getFechaVencimiento());
            ps.setString(6, medicamento.getCodigo());
            ps.executeUpdate();
        }
    }

    /**
     * Elimina un medicamento de la base de datos, según su código.
     */
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM medicamento WHERE codigo = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }
}
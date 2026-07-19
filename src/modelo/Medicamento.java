/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author HP
 */
/**
 * Representa un medicamento del inventario de farmacia.
 * Esta es la clase Modelo: solo guarda los datos, sin lógica de negocio.
 */
public class Medicamento {

    private String codigo;
    private String nombre;
    private String categoria;
    private int cantidad;
    private double precio;
    private String fechaVencimiento;

    /**
     * Constructor vacío, útil para crear el objeto antes de llenarlo con setters.
     */
    public Medicamento() {
    }

    /**
     * Constructor completo, para crear un medicamento con todos sus datos de una vez.
     */
    public Medicamento(String codigo, String nombre, String categoria,
                        int cantidad, double precio, String fechaVencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.precio = precio;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * Devuelve una representación en texto del medicamento, útil para pruebas.
     */
    @Override
    public String toString() {
        return "Medicamento{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", cantidad=" + cantidad +
                ", precio=" + precio +
                ", fechaVencimiento='" + fechaVencimiento + '\'' +
                '}';
    }
}
package negocio;

import datos.MedicamentoDAO;
import modelo.Medicamento;

import java.util.List;

public class MedicamentoNegocio {

    //Atributo DAO
    private MedicamentoDAO dao;

    //Constructor
    public MedicamentoNegocio() {
        dao = new MedicamentoDAO();
    }


    // VALIDACIONES

    private void validar(Medicamento medicamento) throws MedicamentoException {

        if (medicamento == null) {
            throw new MedicamentoException("El medicamento no puede ser nulo.");
        }

        if (medicamento.getCodigo() == null ||
                medicamento.getCodigo().trim().isEmpty()) {

            throw new MedicamentoException("Debe ingresar el código.");
        }

        if (medicamento.getNombre() == null ||
                medicamento.getNombre().trim().isEmpty()) {

            throw new MedicamentoException("Debe ingresar el nombre.");
        }

        if (medicamento.getCategoria() == null ||
                medicamento.getCategoria().trim().isEmpty()) {

            throw new MedicamentoException("Debe seleccionar una categoría.");
        }

        if (medicamento.getCantidad() < 0) {
            throw new MedicamentoException("La cantidad no puede ser negativa.");
        }

        if (medicamento.getPrecio() <= 0) {
            throw new MedicamentoException("El precio debe ser mayor que cero.");
        }

        if (medicamento.getFechaVencimiento() == null) {
            throw new MedicamentoException("Debe ingresar la fecha de vencimiento.");
        }

    }


    //METODOS

    // AGREGAR

    public void agregar(Medicamento medicamento) throws MedicamentoException {

        validar(medicamento);

        try {

            dao.agregar(medicamento);

        } catch (Exception e) {

            throw new MedicamentoException(e.getMessage());

        }

    }


    //BUSCAR

    public Medicamento buscar(String codigo) throws MedicamentoException {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new MedicamentoException("Debe ingresar el código.");
        }

        try {

            return dao.buscarPorId(codigo);

        } catch (Exception e) {

            throw new MedicamentoException(e.getMessage());

        }

    }

    // LISTAR

    public List<Medicamento> listar() throws MedicamentoException {

        try {

            return dao.listar();

        } catch (Exception e) {

            throw new MedicamentoException(e.getMessage());

        }

    }

    // ACTUALIZAR

    public void actualizar(Medicamento medicamento) throws MedicamentoException {

        validar(medicamento);

        try {

            dao.actualizar(medicamento);

        } catch (Exception e) {

            throw new MedicamentoException(e.getMessage());

        }

    }


    // ELIMINAR

    public void eliminar(String codigo) throws MedicamentoException {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new MedicamentoException("Debe ingresar el código.");
        }

        try {

            dao.eliminar(codigo);

        } catch (Exception e) {

            throw new MedicamentoException(e.getMessage());

        }

    }

}
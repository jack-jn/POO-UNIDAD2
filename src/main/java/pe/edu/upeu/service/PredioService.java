package pe.edu.upeu.service;

import pe.edu.upeu.model.Predio;

import java.util.List;
import java.util.Optional;

public interface PredioService {
    Predio save(Predio predio);
    Predio update(Predio predio);
    void delete (String clavecatastral);
    Optional<Predio> findById (String clavecatastral);
    List<Predio> findAll();

    Predio listar();

    void guardar(Predio p);

    void eliminar(int index);

    void actualizar(int index, Predio p);

    Predio filtrarPorMonto(double monto);

    Predio filtrarPorAnios(int anios);

    void actualizarEstadoPago(int index, String pagado);
}

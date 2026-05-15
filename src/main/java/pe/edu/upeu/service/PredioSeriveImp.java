package pe.edu.upeu.service;

import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import pe.edu.upeu.model.Predio;
import pe.edu.upeu.repository.PredioRepository;

import java.util.List;
import java.util.Optional;
@Transactional
@Singleton
public class PredioSeriveImp implements PredioService {

    private PredioRepository repo;

    public PredioSeriveImp() {
        this.repo = repo;
    }

    @Override
    public Predio save(Predio predio) {
        return repo.save(predio);
    }

    @Override
    public Predio update(Predio predio) {
        return repo.update(predio);
    }

    @Override
    public void delete(String clavecatastral) {
        repo.deleteById(clavecatastral);

    }

    @Override
    public Optional<Predio> findById(String clavecatastral) {
        return repo.findById(clavecatastral);
    }

    @Override
    public List<Predio> findAll() {
        return repo.findAll();
    }

    @Override
    public Predio listar() {
        return null;
    }

    @Override
    public void guardar(Predio p) {

    }

    @Override
    public void eliminar(int index) {

    }

    @Override
    public void actualizar(int index, Predio p) {

    }

    @Override
    public Predio filtrarPorMonto(double monto) {
        return null;
    }

    @Override
    public Predio filtrarPorAnios(int anios) {
        return null;
    }

    @Override
    public void actualizarEstadoPago(int index, String pagado) {

    }
}

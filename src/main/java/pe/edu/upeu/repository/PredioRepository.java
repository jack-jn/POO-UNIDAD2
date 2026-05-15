package pe.edu.upeu.repository;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import pe.edu.upeu.model.Predio;

import java.util.List;

@JdbcRepository(dialect = Dialect.H2)
public interface PredioRepository extends CrudRepository<Predio, String> {

    List<Predio> findByPropietarioContainsIgnoreCase(String propietario);

    List<Predio> findByClaveCatastralContains(String claveCatastral);
}
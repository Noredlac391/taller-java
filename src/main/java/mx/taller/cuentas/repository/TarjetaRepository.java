package mx.taller.cuentas.repository;

import mx.taller.cuentas.model.Tarjeta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TarjetaRepository extends JpaRepository<Tarjeta, Long> {

    Optional<Tarjeta> findByNumero(String numero);

}
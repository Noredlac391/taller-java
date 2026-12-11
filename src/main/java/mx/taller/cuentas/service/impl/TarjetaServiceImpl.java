package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;
import mx.taller.cuentas.service.TarjetaService;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.exception.DatoInvalidoException;

@Service
public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaServiceImpl(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    @Override
    public List<Tarjeta> listar() {
        return tarjetaRepository.findAll();
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return tarjetaRepository.findById(id)
            .orElseThrow(() -> new TarjetaNoEncontradaException(id));
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {

        validarLimite(limite);

        Tarjeta tarjeta = new Tarjeta(numero, tipo, limite);

        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {

        Tarjeta tarjeta = buscarPorId(id);

        validarLimite(limite);

        tarjeta.setTipo(tipo);
        tarjeta.setLimite(limite);

        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public void eliminar(Long id) {

        Tarjeta tarjeta = buscarPorId(id);

        tarjetaRepository.delete(tarjeta);
    }

    private void validarLimite(BigDecimal limite) {

        if (limite == null || limite.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DatoInvalidoException(
                "El limite debe ser mayor que cero"
            );
        }
    }
}
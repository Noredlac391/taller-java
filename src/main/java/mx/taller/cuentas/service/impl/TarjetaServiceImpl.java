package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;

import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;
import mx.taller.cuentas.service.TarjetaService;

public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaServiceImpl(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    @Override
    public List<Tarjeta> listar() {
        return null;
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return null;
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {
        return null;
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {
        return null;
    }

    @Override
    public void eliminar(Long id) {
    }
}
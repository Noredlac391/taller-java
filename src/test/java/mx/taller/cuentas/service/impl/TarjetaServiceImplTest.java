package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class TarjetaServiceImplTest {

    @Mock
    private TarjetaRepository tarjetaRepository;

    @InjectMocks
    private TarjetaServiceImpl tarjetaService;

    // Prueba 1: Crear tarjeta correctamente
    @Test
    void crearCorrectamente() {

        Tarjeta tarjeta = new Tarjeta(
            "4000123412341234",
            "CREDITO",
            new BigDecimal("5000.00")
        );

        when(tarjetaRepository.save(any(Tarjeta.class)))
            .thenReturn(tarjeta);

        Tarjeta resultado = tarjetaService.crear(
            "4000123412341234",
            "CREDITO",
            new BigDecimal("5000.00")
        );

        assertSame(tarjeta, resultado);

        verify(tarjetaRepository).save(any(Tarjeta.class));
    }

    // Prueba 2: Crear tarjeta con limite cero
    @Test
    void crearConLimiteCero() {

        assertThrows(DatoInvalidoException.class, () ->
            tarjetaService.crear(
                "4000123412341234",
                "CREDITO",
                BigDecimal.ZERO
            )
        );

        verify(tarjetaRepository, never())
            .save(any(Tarjeta.class));
    }

    // Prueba 3: Buscar tarjeta existente
    @Test
    void buscarPorIdCorrectamente() {

        Tarjeta tarjeta = new Tarjeta(
            "4000123412341234",
            "CREDITO",
            new BigDecimal("5000.00")
        );

        when(tarjetaRepository.findById(1L))
            .thenReturn(Optional.of(tarjeta));

        Tarjeta resultado = tarjetaService.buscarPorId(1L);

        assertSame(tarjeta, resultado);

        verify(tarjetaRepository).findById(1L);
    }

    // Prueba 4: Buscar tarjeta inexistente
    @Test
    void buscarPorIdNoEncontrado() {

        when(tarjetaRepository.findById(1L))
            .thenReturn(Optional.empty());

        assertThrows(
            TarjetaNoEncontradaException.class,
            () -> tarjetaService.buscarPorId(1L)
        );

        verify(tarjetaRepository).findById(1L);
    }
}
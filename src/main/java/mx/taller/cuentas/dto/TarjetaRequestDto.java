package mx.taller.cuentas.dto;

import java.math.BigDecimal;

public class TarjetaRequestDto {

    private String numero;
    private String tipo;
    private BigDecimal limite;

    public TarjetaRequestDto() {
    }

    public TarjetaRequestDto(String numero, String tipo, BigDecimal limite) {
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getLimite() {
        return limite;
    }

    public void setLimite(BigDecimal limite) {
        this.limite = limite;
    }
}
package mx.taller.cuentas.model;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name = "tarjetas")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    private String tipo;

    @Column(precision = 19, scale = 2)
    private BigDecimal limite;

    public Tarjeta() {
    }

    public Tarjeta(String numero, String tipo, BigDecimal limite) {
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    // Aquí debes generar los getters y setters.
}
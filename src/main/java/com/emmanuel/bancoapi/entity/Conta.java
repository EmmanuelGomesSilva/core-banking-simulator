package com.emmanuel.bancoapi.entity;

import com.emmanuel.bancoapi.exception.InvalidBalanceException;
import com.emmanuel.bancoapi.exception.SaldoInsuficienteException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "contas")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "numero_conta", length = 20, nullable = false, unique = true)
    private String numeroConta;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoConta tipoConta;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;


    private BigDecimal normalizar(BigDecimal valor){
        if (valor == null){
            throw new InvalidBalanceException("Valor não pode ser nulo");
        }

        valor = valor.setScale(2,RoundingMode.HALF_EVEN);

        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new InvalidBalanceException("Valor deve ser maior que zero");
        }
        return valor;
    }

    public void  depositar(BigDecimal valor){
        valor = normalizar(valor);
        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor){
        valor = normalizar(valor);

        if (this.saldo.compareTo(valor) < 0){
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        this.saldo = this.saldo.subtract(valor);
    }
}

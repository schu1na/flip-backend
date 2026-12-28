package com.flip.flipbackend.entity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.flip.flipbackend.entity.enums.TransacaoStatus;
import com.flip.flipbackend.entity.enums.TransacaoTipo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transacao")
public class Transacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_conta", nullable = false)
    private Conta conta;

    @Column(name = "id_padrao_recorrencia")
    private UUID idPadraoRecorrencia;

    @Column(name = "id_transferencia")
    private UUID idTransferencia;

    @Column(name = "valor", nullable = false, precision = 19, scale = 2)
    private BigDecimal valor;

    @Column(name = "tipo", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private TransacaoTipo tipo;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private TransacaoStatus status;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "data_transacao", nullable = false)
    private OffsetDateTime dataTransacao;

    @ManyToMany
    @JoinTable(
        name = "transacao_tag",
        joinColumns = @JoinColumn(name = "id_transacao"),
        inverseJoinColumns = @JoinColumn(name = "id_tag")
    )
    private Set<Tag> tags = new HashSet<Tag>();

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    public UUID getIdPadraoRecorrencia() {
        return idPadraoRecorrencia;
    }

    public void setIdPadraoRecorrencia(UUID idPadraoRecorrencia) {
        this.idPadraoRecorrencia = idPadraoRecorrencia;
    }

    public UUID getIdTransferencia() {
        return idTransferencia;
    }

    public void setIdTransferencia(UUID idTransferencia) {
        this.idTransferencia = idTransferencia;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public TransacaoTipo getTipo() {
        return tipo;
    }

    public void setTipo(TransacaoTipo tipo) {
        this.tipo = tipo;
    }

    public TransacaoStatus getStatus() {
        return status;
    }

    public void setStatus(TransacaoStatus status) {
        this.status = status;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public OffsetDateTime getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(OffsetDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public void setTags(Set<Tag> tags) {
        this.tags = tags;
    }
}

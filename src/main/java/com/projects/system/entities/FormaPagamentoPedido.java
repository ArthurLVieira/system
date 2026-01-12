package com.projects.system.entities;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projects.system.entities.pk.FormaPagamentoPedidoPK;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_forma_pagamento_pedido")
public class FormaPagamentoPedido implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private FormaPagamentoPedidoPK id = new FormaPagamentoPedidoPK();

	private Instant momento;

	private double total;

	public FormaPagamentoPedido() {

	}

	public FormaPagamentoPedido(Pedido pedido, FormaPagamento formaPagamento, double total, Instant momento) {
		id.setPedido(pedido);
		id.setFormaPagamento(formaPagamento);
		this.total = total;
		this.momento = momento;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FormaPagamentoPedido other = (FormaPagamentoPedido) obj;
		return Objects.equals(id, other.id);
	}

	@JsonIgnore
	public Pedido getPedido() {
		return id.getPedido();
	}

	public void setPedido(Pedido pedido) {
		id.setPedido(pedido);
	}

	public FormaPagamento getFormaPagamento() {
		return id.getFormaPagamento();
	}

	public void setFormaPagamento(FormaPagamento formaPagamento) {
		id.setFormaPagamento(formaPagamento);
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public Instant getMomento() {
		return momento;
	}

	public void setMomento(Instant momento) {
		this.momento = momento;
	}

}

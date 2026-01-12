package com.projects.system.entities;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.projects.system.enums.StatusPedido;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import tools.jackson.databind.jsonFormatVisitors.JsonValueFormat;

@Entity
@Table(name = "tb_pedido")
public class Pedido implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private Integer status;

	@JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT")
	private Instant momento;

	@ManyToOne
	@JoinColumn(name = "id_cliente")
	private Usuario usuario;

	@OneToMany(mappedBy = "id.pedido")
	private Set<ItemPedido> itens = new HashSet<>();

	@OneToMany(mappedBy = "id.pedido")
	private Set<FormaPagamentoPedido> formasPagamento = new HashSet<>();

	public Pedido() {
	}

	public Pedido(long id, StatusPedido status, Instant momento, Usuario usuario) {
		this.id = id;
		this.status = status.getCode();
		this.momento = momento;
		this.usuario = usuario;
	}

	public Pedido(StatusPedido status, Instant momento, Usuario usuario) {
		this.status = status.getCode();
		this.momento = momento;
		this.usuario = usuario;
	}

	@Override
	public String toString() {
		return "Pedido [id=" + id + ", momento=" + momento + ", usuario=" + usuario + "]";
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
		Pedido other = (Pedido) obj;
		return id == other.id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public StatusPedido getStatus() {
		return StatusPedido.valueOf(status);
	}

	public void setStatus(StatusPedido status) {
		if (status != null) {
			this.status = status.getCode();
		}
	}

	public Instant getMomento() {
		return momento;
	}

	public void setMomento(Instant momento) {
		this.momento = momento;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Set<ItemPedido> getItens() {
		return itens;
	}

	public Set<FormaPagamentoPedido> getFormaPagamento() {
		return formasPagamento;
	}

	public double getTotal() {
		double total = 0;
		for (ItemPedido itemPedido : itens) {
			total += itemPedido.getSubTotal();
		}
		return total;
	}

}

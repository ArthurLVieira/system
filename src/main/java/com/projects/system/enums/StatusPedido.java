package com.projects.system.enums;

public enum StatusPedido {
	AGUARDANDOPAGAMENTO(1), PAGO(2), ENVIAADO(3), ENTREGUE(4), CANCELADO(5);

	private int code;

	private StatusPedido(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static StatusPedido valueOf(int code) {
		for (StatusPedido valuePedido : StatusPedido.values()) {
			if (valuePedido.getCode() == code) {
				return valuePedido;
			}
		}
		throw new IllegalArgumentException("Código inválido");
	}

}

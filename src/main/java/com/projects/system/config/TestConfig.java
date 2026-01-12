package com.projects.system.config;

import java.time.Instant;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.projects.system.entities.Categoria;
import com.projects.system.entities.FormaPagamento;
import com.projects.system.entities.FormaPagamentoPedido;
import com.projects.system.entities.ItemPedido;
import com.projects.system.entities.Pedido;
import com.projects.system.entities.Produto;
import com.projects.system.entities.Usuario;
import com.projects.system.entities.pk.ItemPedidoPK;
import com.projects.system.enums.StatusPedido;
import com.projects.system.repositories.CategoriaRepository;
import com.projects.system.repositories.FormaPagamentoPedidoRepository;
import com.projects.system.repositories.FormaPagamentoRepository;
import com.projects.system.repositories.ItemPedidoRepository;
import com.projects.system.repositories.PedidoRepository;
import com.projects.system.repositories.ProdutoRepository;
import com.projects.system.repositories.UsuarioRepository;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private PedidoRepository pedidoRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Autowired
	private ProdutoRepository produtoRepository;

	@Autowired
	private ItemPedidoRepository itemPedidoRepository;

	@Autowired
	private FormaPagamentoRepository formaPagamentoRepository;

	@Autowired
	private FormaPagamentoPedidoRepository formaPagamentoPedidoRepository;

	@Override
	public void run(String... args) throws Exception {
		FormaPagamento fp1 = new FormaPagamento("dinheiro");
		FormaPagamento fp2 = new FormaPagamento("pix");

		Usuario u1 = new Usuario("Arthur", "arthurvitor8500@gmail.com", "64992043425", "123");
		Usuario u2 = new Usuario("Arthur", "arthurvitor8500@gmail.com", "64992043425", "123");

		Pedido p1 = new Pedido(StatusPedido.AGUARDANDOPAGAMENTO, Instant.parse("2019-06-20T19:53:07Z"), u2);
		Pedido p2 = new Pedido(StatusPedido.AGUARDANDOPAGAMENTO, Instant.parse("2019-06-20T19:53:07Z"), u1);

		Categoria c1 = new Categoria("pesados");
		Categoria c2 = new Categoria("frios");
		Categoria c3 = new Categoria("açougue");
		Categoria c4 = new Categoria("frescos");

		Produto pro1 = new Produto("carne", "carne de vaca", 45.00, "caminho");
		Produto pro2 = new Produto("frango", "carne de vaca", 45.00, "caminho");

		produtoRepository.saveAll(Arrays.asList(pro1, pro2));
		categoriaRepository.saveAll(Arrays.asList(c1, c2, c3, c4));

		pro1.addCategorias(c1);
		pro1.addCategorias(c2);
		pro1.addCategorias(c3);
		pro1.addCategorias(c4);

		pro2.addCategorias(c1);
		pro2.addCategorias(c2);
		pro2.addCategorias(c3);
		pro2.addCategorias(c4);

		usuarioRepository.saveAll(Arrays.asList(u1, u2));
		formaPagamentoRepository.saveAll(Arrays.asList(fp1, fp2));
		pedidoRepository.saveAll(Arrays.asList(p1, p2));
		produtoRepository.saveAll(Arrays.asList(pro1, pro2));

		ItemPedido ip1 = new ItemPedido(p2, pro1, 2, pro1.getPreco());
		ItemPedido ip2 = new ItemPedido(p2, pro2, 5, pro2.getPreco());

		itemPedidoRepository.saveAll(Arrays.asList(ip1, ip2));

		p2.getItens().add(ip1);
		p2.getItens().add(ip2);

		FormaPagamentoPedido fmp1 = new FormaPagamentoPedido(p2, fp1, p2.getTotal(),
				Instant.parse("2019-06-20T19:53:07Z"));

		formaPagamentoPedidoRepository.saveAll(Arrays.asList(fmp1));
	}

}

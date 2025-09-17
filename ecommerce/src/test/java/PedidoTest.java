import negocio.EstadoCancelado;
import negocio.EstadoEntregue;
import negocio.EstadoEnviado;
import negocio.EstadoProblemaEntrega;
import negocio.Pedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoTest {
    
    private Pedido pedido;

    @BeforeEach
    public void setUp() {
        pedido = new Pedido();
        System.out.println("Setup executado - Novo Pedido criado");
    }

    @Test
    public void testProcessarPagamentoComValorCorreto() {
        // Teste: pagamento com valor correto
        pedido.processarPagamento(0, 49.99);
        // Deve mudar para EstadoEnviado
        assertTrue(pedido.getEstadoAtual() instanceof EstadoEnviado);
    }

    @Test
    public void testProcessarPagamentoComValorIncorreto() {
        // Teste: pagamento com valor incorreto
        pedido.processarPagamento(0, 30.00);
        // Deve mudar para EstadoCancelado
        assertTrue(pedido.getEstadoAtual() instanceof EstadoCancelado);
    }

    @Test
    public void testProcessarPagamentoComIndiceInvalido() {
        // Teste: pagamento com índice inválido
        pedido.processarPagamento(10, 49.99);
        // Deve mudar para EstadoCancelado
        assertTrue(pedido.getEstadoAtual() instanceof EstadoCancelado);
    }

    @Test
    public void testFluxoCompletoPedido() {
        // Teste fluxo completo: pagamento -> envio -> recebimento
        pedido.processarPagamento(1, 39.99); // Pagamento correto
        pedido.enviarItem(); // Envia item
        pedido.receberItem(1); // Recebe item correto
        
        // Deve estar no estado Entregue
        assertTrue(pedido.getEstadoAtual() instanceof EstadoEntregue);
    }

    @Test
    public void testReceberItemErrado() {
        // Teste: receber item diferente do enviado
        pedido.processarPagamento(0, 49.99); // Pagamento correto
        pedido.enviarItem(); // Envia item 0
        pedido.receberItem(1); // Tenta receber item 1 (errado)
        
        // Deve estar no estado ProblemaEntrega
        assertTrue(pedido.getEstadoAtual() instanceof EstadoProblemaEntrega);
    }

    @Test
    public void testCancelarPedidoPendente() {
        // Teste: cancelar pedido pendente
        pedido.cancelarPedido();
        
        // Deve estar no estado Cancelado
        assertTrue(pedido.getEstadoAtual() instanceof EstadoCancelado);
    }
    
}

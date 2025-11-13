package remocaodeflags;

/**
 * EXERCÍCIO: Remoção de Flags
 * 
 * PROBLEMA: O código usa uma flag booleana para controlar o comportamento,
 * tornando o método difícil de entender e manter.
 * 
 * TAREFA: Remova a flag e crie métodos separados para cada comportamento.
 * 
 * DICA: Flags tornam o código menos claro. Prefira métodos separados ou polimorfismo.
 */
public class ProcessadorPedido {
    
    public void processar(Pedido pedido, boolean aplicarDesconto) {
        double valor = pedido.getValor();

        valor = getValor(aplicarDesconto, valor);

        pedido.setValor(valor);
    }

    private static double getValor(boolean aplicarDesconto, double valor) {
        if (aplicarDesconto) {
            valor = valor * 0.9;
            System.out.println("Desconto aplicado: " + valor);
        } else {
            System.out.println("Valor sem desconto: " + valor);
        }
        return valor;
    }
}


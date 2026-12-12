import java.util.InputMismatchException;

public class Transferencia extends Transacao{

    private Conta contaOrigem;
    private Conta contaDestino;

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    public Transferencia(int id, double valor, Conta contaOrigem, Conta contaDestino) {
        super(id, valor, "Transferencia");
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    @Override
    public boolean executar() {
        if ( contaDestino == null){
            System.out.println("*** Conta invalida ***");
            return false;
        }
        try {
            contaOrigem.sacar(getValor());
            contaDestino.depositar(getValor());
            contaDestino.adicionarTransacao(this);
            return true;
        }catch (InputMismatchException e){
            System.out.println("***dados invalidos***");
            return false;
        }
    }

    @Override
    public String getDescricao() {
        return "Transacao{" +
                "id = " + getId() + '\'' +
                "Conta origem = " + getContaOrigem().getNumero() +
                "Conta destino = " + getContaDestino().getNumero() +
                ", valor = " + getValor() + '\'' +
                ", data = " + getTempo() +
                ", tipo = '" + getTipo();

    }
}

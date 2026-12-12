import java.util.InputMismatchException;

public class Deposito extends Transacao{

    private Conta contaDestino;

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) {
        this.contaDestino = contaDestino;
    }

    public Deposito(int id, double valor, Conta contaDestino) {
        super(id, valor, "Deposito");
        setContaDestino(contaDestino);
    }

    @Override
    public boolean executar() {
        if ( contaDestino == null){
            System.out.println("*** Conta invalida ***");
            return false;
        }
        try {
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
                "Numero = #" + getContaDestino().getNumero() + '\'' +
                "id = " + getId() + '\'' +
                ", valor = " + getValor() + '\'' +
                ", data = " + getTempo() +
                ", tipo = '" + getTipo() + '\'' +
                '}';
    }
}

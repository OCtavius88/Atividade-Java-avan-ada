import java.util.InputMismatchException;

public class Saque extends Transacao {

    private Conta contaOrigem;

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(Conta contaOrigem) {
        this.contaOrigem = contaOrigem;
    }

    public Saque(int id, double valor, Conta contaOrigem) {
        super(id, valor, "Saque");
        setContaOrigem(contaOrigem);
    }

    @Override
    public boolean executar() {
        if (contaOrigem == null) {
            System.out.println("*** Conta invalida ***");
            return false;
        }
        try {
            contaOrigem.sacar(getValor());
            contaOrigem.adicionarTransacao(this);
            return true;
        } catch (InputMismatchException e) {
            System.out.println("***dados invalidos***");
            return false;
        }
    }

    @Override
    public String getDescricao() {
        return "Transacao{" +
                "Numero = #" + getContaOrigem().getNumero() + '\'' +
                "id = " + getId() + '\'' +
                ", valor = " + getValor() + '\'' +
                ", data = " + getTempo() +
                ", tipo = '" + getTipo() + '\'' +
                '}';
    }
}

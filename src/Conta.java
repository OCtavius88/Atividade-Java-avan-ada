import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class Conta {

    private int numero;
    private double saldo = 0;
    private Cliente cliente;
    private Cliente titular;
    private List<Transacao> historico = new ArrayList<Transacao>();



    @Override
    public String toString() {
        return "Conta{" +
                "numero = " + numero +
                ", saldo = " + saldo +
                ", cliente = " + cliente +
                ", titular = " + titular +
                ", historico = " + historico +
                '}';
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
        this.historico = new ArrayList<>();
    }

    public double depositar(double valor) throws InputMismatchException {
        if (valor <= 0) {
            throw new InputMismatchException();

        } else {
            saldo = saldo + valor;
            return saldo;
        }

    }

    public double sacar(double valor) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException();

        }
        if (valor > saldo) {
            throw new IllegalArgumentException();

        } else {
            saldo = saldo - valor;
            return saldo;

        }
    }

    public void mostrarNumero(){
        System.out.println("Numero: " + numero);
        System.out.println("====================");
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: " + saldo);
        System.out.println("===================");
    }


    public void mostrarHistorico() {
        System.out.println("Historico: " + historico);
        System.out.println("===================");
    }

    public void adicionarTransacao(Transacao t) {
        historico.add(t);
    }
}

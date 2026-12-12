import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Objects;

public abstract class Transacao {

    private final int id;
    private double valor;
    private LocalDateTime data = LocalDateTime.now();
    private String tipo;

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private String tempo = data.format(fmt);

    @Override
    public String toString() {
        return "Transacao{" +
                "id=" + id +
                ", valor=" + valor +
                ", tipo='" + tipo + '\'' +
                ", tempo='" + tempo + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transacao transacao = (Transacao) o;
        return id == transacao.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String getTempo() {
        return tempo;
    }

    public int getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }



    public Transacao(final int id, double valor, String tipo) {

        this.id = id;

        if (valor <= 0) {
            throw new InputMismatchException();
        }else
            this.valor = valor;

        if (tipo == null||tipo.isBlank()) {
            throw new InputMismatchException();
        }else
            this.tipo = tipo;

        this.tempo = tempo;
    }

    public void mostrar(){
        System.out.println("ID: " + getId());
        System.out.println("Valor: " + getValor());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Data: " + getTempo());
        System.out.println("=========================");
    }

    public abstract boolean executar();

    public abstract String getDescricao();
}

import java.util.InputMismatchException;
import java.util.Objects;

public class Cliente {

    private final int id;
    private String nome;
    private String cpf;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws InputMismatchException {
        if (nome == null || nome.isBlank()) {
            throw new InputMismatchException();
        }else
            this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) throws InputMismatchException {
        if (nome == null || nome.isBlank()) {
            throw new InputMismatchException();
        }else
            this.cpf = cpf;
    }

    public Cliente(final int id, String nome, String cpf) {
        this.id = id;
        setNome(nome);
        setCpf(cpf);
    }

    public void mostra() {
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("=========================");
    }
}

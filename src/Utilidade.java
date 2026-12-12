import java.util.InputMismatchException;

public class Utilidade {
    private static int id = 0;
    private static int numeroDeClientes = 0;
    private static int numeroDeContas = 0;

    public static int geradorDeId(){
        id = ++id;
        return id;
    }

    public static int geradorDeNumeroDeConta(){
        numeroDeContas = ++numeroDeContas;
        return numeroDeClientes;
    }

    public static void validarCPF(String cpf){
        if(cpf.length() != 11 || !cpf.matches("[0-9]+")){
            throw new InputMismatchException("CPF invalido");
        }
    }

    public static void validarNome(String nome){
        if(nome.trim().length() < 3 || !nome.matches("[\\p{L} ]+")){
            throw new InputMismatchException("Nome invalido");
        }
    }

    public static int consultaCliente(){
        return numeroDeClientes;
    }

    public static void decrementaiCliente(){
        if(numeroDeClientes < 0){
            numeroDeClientes = 0;
        }else
            numeroDeClientes--;
    }

    public static void incrementaCliente(){
        numeroDeClientes++;
    }

}

import java.util.HashMap;
import java.util.HashSet;

public class EmpresaFinanceira {


    private final HashMap<Integer, Conta> contas = new HashMap<>();
    HashSet<Transacao> transacoes = new HashSet<>();

    public void adicionarConta(Conta conta){
        contas.put(conta.getNumero(), conta);
    }

    public Conta mostraContas(int numero){
        return contas.get(numero);
    }

    public boolean conversão(int contaOriginal, int contaDestino, String moedaO, String moedaD, double valor){
        Conta contaO = contas.get(contaOriginal);
        Conta contaD = contas.get(contaDestino);
        if(contaO == null){
            System.out.println("***Erro!***");
            return false;
        }
        if(contaD == null){
            System.out.println("***Erro!***");
            return false;
        }
        ConversaoMoeda conv = new ConversaoMoeda(Utilidade.geradorDeId(), valor,contaO, contaD, moedaO, moedaD);
        if (conv.executar()){
            transacoes.add(conv);
            System.out.print(conv.getDescricao());
            System.out.println("Convertido com sucesso!");
            return true;
        }
        return false;
    }

    public boolean depositar(int numero, double valor){
        Conta conta = contas.get(numero);
        if(conta == null){
            System.out.println("***Erro!***");
            return false;
        }
        Deposito d = new Deposito(Utilidade.geradorDeId(), valor, conta);
        if (d.executar()){
            transacoes.add(d);
            System.out.print(d.getDescricao());
            System.out.println("***Depositado com sucesso!***");
            return true;
        }
        return false;
    }

    public boolean saque(int numero, double valor){
        Conta conta = contas.get(numero);
        if(conta == null){
            System.out.println("***Erro!***");
            return false;
        }
        Saque s = new Saque(Utilidade.geradorDeId(), valor, conta);
        if (s.executar()){
            transacoes.add(s);
            System.out.print(s.getDescricao());
            System.out.println("***sacado com sucesso!***");
            return true;
        }
        return false;
    }

    public boolean transferir(int numeroOrigem, int numeroDestino, double valor){
        Conta contaO =  contas.get(numeroOrigem);
        Conta contaD =  contas.get(numeroDestino);

        if(contaO == null){
            System.out.println("***Erro!***");
            return false;
        }
        if(contaD == null){
            System.out.println("***Erro!***");
            return false;
        }

        Transferencia tr = new Transferencia(Utilidade.geradorDeId(),valor,contaO,contaD);
        if (tr.executar()){
            transacoes.add(tr);
            System.out.print(tr.getDescricao());
            System.out.println("***Transferencia com sucesso!***");
            return true;
        }
        return false;
    }

    private final HashMap<Integer, Cliente> empresa = new HashMap<>();

    public void empresaAdd(Integer id, Cliente cliente) {
            empresa.put(id, cliente);
    }
    public void listaDeClientes(){
        empresa.forEach((id, cliente) -> cliente.mostra());
    }

    public void buscaCliente(int id){
        empresa.entrySet().stream()
                .filter(entry -> entry.getValue().getId() == id)
                .forEach(entry -> entry.getValue().mostra());
    }

    public boolean removerCliente(int id){
        boolean removido = empresa.entrySet()
                .removeIf(entry -> entry.getValue().getId() == id);

        if(removido){
            Utilidade.decrementaiCliente();
            System.out.println("Removido com sucesso!");
        }else
            System.out.println("erro!");

        return removido;

    }

    public void buscarPorCpf(String cpf){
        empresa.entrySet().stream()
                .filter(entry -> entry.getValue().getCpf().equals(cpf))
                .forEach(entry -> entry.getValue().mostra());
    }



}

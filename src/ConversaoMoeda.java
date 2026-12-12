public class ConversaoMoeda extends Transacao{

    private Conta contaOriginal;
    private Conta contaDestino;
    private String moedaOriginal;
    private String moedaDestino;
    private double valorConvertido;

    public Conta getContaOriginal() {
        return contaOriginal;
    }

    public void setContaOriginal(Conta contaOriginal) throws IllegalArgumentException{
        if(contaOriginal == null){
            throw new IllegalArgumentException();
        }else if(contaDestino == contaOriginal){
            throw new IllegalArgumentException();
        }else
            this.contaOriginal = contaOriginal;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) throws IllegalArgumentException{
        if(contaDestino == null){
            throw new IllegalArgumentException();
        }else if(contaDestino == contaOriginal){
            throw new IllegalArgumentException();
        }else
            this.contaDestino = contaDestino;

    }

    public String getMoedaOriginal() {
        return moedaOriginal;
    }

    public void setMoedaOriginal(String moedaOriginal) {
        this.moedaOriginal = moedaOriginal;
    }

    public String getMoedaDestino() {
        return moedaDestino;
    }

    public void setMoedaDestino(String moedaDestino) {
        this.moedaDestino = moedaDestino;
    }

    public ConversaoMoeda(int id, double valor, Conta contaOriginal, Conta contaDestino, String moedaOriginal, String moedaDestino) {
        super(id, valor, "Conversão");
        this.contaOriginal = contaOriginal;
        this.contaDestino = contaDestino;
        this.moedaOriginal = moedaOriginal;
        this.moedaDestino = moedaDestino;
    }

    @Override
    public boolean executar() {

        try {
            if ( contaDestino == null || contaOriginal == null){
                System.out.println("*** Conta invalida ***");
                return false;
            }
            if (moedaOriginal == moedaDestino){
                System.out.println("*** Moeda invalida ***");
                return false;
            }
            if (contaOriginal.getSaldo() < 0){
                System.out.println("*** Saldo insuficiente ***");
                return false;
            }

            double resultado = ConversorMoeda.converter(getValor(), getMoedaOriginal(), getMoedaDestino());
            this.valorConvertido = resultado;


            contaOriginal.sacar(getValor());
            contaDestino.depositar(resultado);

            contaDestino.adicionarTransacao(this);
            contaOriginal.adicionarTransacao(this);
            return true;

        }catch (IllegalArgumentException e){
            System.out.println("***Operação apresenta falha***");
            return false;
        }
    }

    @Override
    public String getDescricao() {
        return "Conversao{" +
                "id = " + getId() + '\'' +
                "Valor origem = " + getValor()+ getMoedaOriginal() + '\'' +
                "saldo atual = " + valorConvertido + getMoedaDestino() +'\'' +
                ", data = " + getTempo() +
                ", tipo = '" + getTipo() + '\'' +
                '}';
    }
}

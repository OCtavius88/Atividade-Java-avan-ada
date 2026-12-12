public class ConversorMoeda {

    private static final double BRL = 1.00;
    private static final double EUR = 6.00;
    private static final double USD = 5.00;

    private static double obterTaxa(String moeda){

        if (moeda == null){
            throw new IllegalArgumentException("Moeda nula!");
        }

        if (moeda.equalsIgnoreCase("BRL")){
            return BRL;

        }
        else if (moeda.equalsIgnoreCase("EUR")){
            return EUR;

        }
        else if (moeda.equalsIgnoreCase("USD")){
            return USD;

        }else {
            throw new IllegalArgumentException("Moeda nao suportada: " + moeda);
        }

    }

    public static double converter(double valor, String origem, String destino){
        if (valor <= 0){
            throw new IllegalArgumentException("Valor invalido!");

        } else if (origem == null|| origem.isBlank()|| destino == null|| destino.isBlank()){
            throw new IllegalArgumentException("Origem ou destino nula!");

        }else {
            double valorReal = valor * obterTaxa(origem);
            double resultado = valorReal / obterTaxa(destino);
            return resultado;

        }

    }
}

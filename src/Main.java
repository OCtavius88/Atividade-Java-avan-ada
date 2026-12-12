import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmpresaFinanceira empresa = new EmpresaFinanceira();
        String mensagem = "========= SISTEMA FINANCEIRO =========\n" +
                "0 - Sair\n" +
                "1 - Cadastrar cliente\n" +
                "2 - Listar clientes\n" +
                "3 - Buscar cliente\n" +
                "4 - Remover cliente\n" +
                "5 - Quantidade clientes\n" +
                "6 - Buscar por CPF\n" +
                "\n" +
                "7 - Realizar deposito\n" +
                "8 - Realizar saque\n" +
                "9 - Realizar transferencia\n" +
                "10 - Converter moeda\n " +
                "\n" +
                "Escolha:";
        while (true) {
            try {

                System.out.print(mensagem);
                int escolha = sc.nextInt();
                sc.nextLine();

                switch (escolha) {
                    case 0:

                        sc.close();
                        System.exit(0);

                    case 1:

                        while (true) {
                            try {

                                System.out.print("Digite o nome do cliente ou 'sair' para sair: ");
                                String nome = sc.nextLine();

                                if (nome.equalsIgnoreCase("sair")) {
                                    break;
                                }
                                Utilidade.validarNome(nome);

                                System.out.print("Digite o CPF do cliente: ");
                                String cpf = sc.nextLine();
                                Utilidade.validarCPF(cpf);

                                Cliente c = new Cliente(Utilidade.geradorDeId(), nome, cpf);
                                Utilidade.incrementaCliente();

                                Conta co = new Conta(Utilidade.geradorDeNumeroDeConta(), c);


                                empresa.empresaAdd(c.getId(), c);
                                empresa.adicionarConta(co);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                        break;

                    case 2:
                        System.out.println("=========lista=========");
                        empresa.listaDeClientes();
                        break;

                    case 3:
                        while (true) {
                            try {

                                System.out.print("Digite o id para a busca ou '0' para sair: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                if (id == 0) {
                                    break;
                                }

                                empresa.buscaCliente(id);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                        break;

                    case 4:
                        while (true) {
                            try {

                                System.out.print("Digite o id para a remover ou '0' para sair: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                if (id == 0) {
                                    break;
                                }

                                empresa.removerCliente(id);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("=======================================");
                        System.out.println("Quantidade de clientes: " + Utilidade.consultaCliente());
                        System.out.println("=======================================");
                        break;

                    case 6:

                        while (true) {
                            try {

                                System.out.print("Digite o CPF para a busca ou 'sair' para sair: ");
                                String CPF = sc.nextLine();
                                sc.nextLine();

                                if (CPF.equalsIgnoreCase("sair")) {
                                    break;
                                }

                                empresa.buscarPorCpf(CPF);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                        break;

                    case 7:
                        while (true) {
                            try {

                                System.out.print("Digite o numero da conta ou '0' para sair: ");
                                int conta = sc.nextInt();
                                sc.nextLine();

                                if (conta == 0) {
                                    break;
                                }

                                System.out.print("digite o valor do deposito: ");
                                double deposito = sc.nextDouble();
                                sc.nextLine();

                                empresa.depositar(conta, deposito);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                                sc.nextLine();
                            }
                        }
                        break;

                    case 8:
                        while (true) {
                            try {

                                System.out.print("Digite o numero da conta ou '0' para sair: ");
                                int conta = sc.nextInt();
                                sc.nextLine();

                                if (conta == 0) {
                                    break;
                                }

                                System.out.print("digite o valor do saque: ");
                                double saque = sc.nextDouble();
                                sc.nextLine();

                                empresa.saque(conta, saque);

                            } catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                        break;

                    case 9:
                        while (true) {
                            try {

                                System.out.print("Digite o numero da conta Origem ou '0' para sair: ");

                                int conta = sc.nextInt();
                                sc.nextLine();

                                if (conta == 0) {
                                    break;
                                }

                                System.out.print("digite o numero da conta destino: ");
                                int destino = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Digite o valor da trasferencia: ");
                                double trasferencia = sc.nextDouble();

                                empresa.transferir(conta, destino, trasferencia);

                            }catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                    case 10:
                        while (true) {
                            try {

                                System.out.print("digite o numero da conta Origem ou '0' para sair: ");
                                int conta = sc.nextInt();
                                sc.nextLine();

                                if (conta == 0) {
                                    break;
                                }

                                System.out.print("Digite o numero da conta destino: ");
                                int destino = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Digite o valor da conversão: ");
                                double valor = sc.nextDouble();
                                sc.nextLine();

                                System.out.print("Digite a moeda atual: ");
                                String moeda = sc.nextLine();

                                System.out.print("Tipo de moeda para conversão: ");
                                String tipo = sc.nextLine();

                                empresa.conversão(conta,destino,moeda,tipo,valor);

                            }catch (InputMismatchException e) {
                                System.out.println("***invalido***");
                            }
                        }
                }

            } catch (InputMismatchException e) {
                System.out.println("***invalido***");
                sc.nextLine();
            }
        }
    }
}

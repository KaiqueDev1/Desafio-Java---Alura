import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Informe seus dados iniciais");

        System.out.println("Informe seu nome completo");
        String nome = leitura.nextLine();

        System.out.println("Informe o tipo da sua conta (Corrente/Poupança)");
        String tipoConta = leitura.nextLine();

        System.out.println("Informe o saldo inicial da sua conta:");
        double saldoInicial = leitura.nextDouble();

        System.out.println("\n******************************************");
        System.out.println("Dados iniciais do cliente:\n");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo inicial: " + saldoInicial);
        System.out.println("****************************************\n");

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("Selecione uma opção: ");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Receber valor");
            System.out.println("3 - Transferir valor");
            System.out.println("4 - Sair");

            opcao = leitura.nextInt();

            switch (opcao){
                case 1:
                    System.out.printf("Seu saldo é: R$ %.2f%n", saldoInicial);
                    break;

                case 2:
                    System.out.println("Informe o valor a receber: R$");
                    double valorRecebido = leitura.nextDouble();
                    saldoInicial += valorRecebido;
                    System.out.printf("Saldo atualizado para: R$ %.2f%n", saldoInicial);
                    break;

                case 3:
                    System.out.println("Informe o valor a ser tranferido: ");
                    double valorTransferido = leitura.nextDouble();
                    saldoInicial -= valorTransferido;
                    System.out.printf("Seu saldo atual é de: R$ %.2f%n", saldoInicial);
                    break;
                case 4:
                    leitura.close();
            }
        }



    }
}
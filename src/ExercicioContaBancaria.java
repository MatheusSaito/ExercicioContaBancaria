import java.util.Scanner;

public class ExercicioContaBancaria {

    private final static Scanner scan = new Scanner(System.in);
    private final static ContaBancaria conta = new ContaBancaria();
    private final static RegrasConta regrasConta = new RegrasConta(conta);

    public static void main(String[] args) {
        var opcao = -1;

        do {
            System.out.println("===Escolha uma das opções abaixo===");
            System.out.println("1- Consultar saldo");
            System.out.println("2- Consultar cheque especial");
            System.out.println("3- Depositar dinheiro");
            System.out.println("4- Sacar dinheiro");
            System.out.println("5- Pagar um boleto");
            System.out.println("6- Verificar se a conta está usando cheque especial");
            System.out.println("0- Sair");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) {
                case 1 -> regrasConta.consultarSaldo();
                case 2 -> regrasConta.consultarCheque();
                case 3 -> regrasConta.depositarDinheiro();
                case 4 -> regrasConta.sacarDinheiro();
                case 5 -> regrasConta.pagarBoleto();
                case 6 -> regrasConta.cobrarTaxaChequeEspecial();
                case 0 -> System.out.println("Saindo!");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
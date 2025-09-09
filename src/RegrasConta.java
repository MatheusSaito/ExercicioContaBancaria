import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class RegrasConta {
    private final NumberFormat formatoReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    private double valor_depositado;
    private double valor_saque;
    private double valor_boleto;
    private ContaBancaria conta;
    private Scanner scanner;

    public RegrasConta(ContaBancaria conta) {
        this.conta = conta;
        this.scanner = new Scanner(System.in);
    }

    public void consultarSaldo() {
        double saldoBancario = conta.getSaldo();
        System.out.println("O seu saldo atual da conta é: " + formatoReal.format(saldoBancario));
    }

    public void consultarCheque() {
        double saldoCheque = conta.getCheque();
        System.out.println("O seu saldo do seu cheque especial é: " + formatoReal.format(saldoCheque));
    }

    public void depositarDinheiro() {
        double valor_depositado = 0;

        while (valor_depositado <= 0) {
            System.out.print("Digite o valor para depósito: ");
            if (scanner.hasNextDouble()) {
                valor_depositado = scanner.nextDouble();
                if (valor_depositado <= 0) {
                    System.out.println("Valor inválido. Por favor, digite um valor maior que zero.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next();
            }
        }

        double novo_saldo = conta.getSaldo() + valor_depositado;
        conta.setSaldo(novo_saldo);

        if (novo_saldo <= 500) {
            conta.setCheque(50);
        } else {
            conta.setCheque(novo_saldo * 0.5);
        }

        System.out.println("Depósito realizado com sucesso. Novo saldo: " + formatoReal.format(novo_saldo));
        System.out.println("Limite do cheque especial: " + formatoReal.format(conta.getCheque()));
    }

    public void sacarDinheiro() {
        double valor_saque = 0;

        while (valor_saque <= 0) {
            System.out.print("Digite o valor para saque: ");
            if (scanner.hasNextDouble()) {
                valor_saque = scanner.nextDouble();
                if (valor_saque <= 0) {
                    System.out.println("Valor inválido. Por favor, digite um valor maior que zero.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next();
            }
        }

        double saldo = conta.getSaldo();
        double limiteCheque = conta.getCheque();
        double saldo_disponivel = saldo + limiteCheque;

        if (valor_saque > saldo_disponivel) {
            System.out.println("Valor para saque indisponível.");
            return;
        }

        double novo_saldo = saldo - valor_saque;
        conta.setSaldo(novo_saldo);

        System.out.println("Saque realizado com sucesso. Novo saldo: " + formatoReal.format(novo_saldo));
        cobrarTaxaChequeEspecial();
    }

    public void pagarBoleto() {
        double valor_boleto = 0;

        while (valor_boleto <= 0) {
            System.out.print("Digite o valor do boleto: ");
            if (scanner.hasNextDouble()) {
                valor_boleto = scanner.nextDouble();
                if (valor_boleto <= 0) {
                    System.out.println("Valor inválido. Por favor, digite um valor maior que zero.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next();
            }
        }

        double saldo = conta.getSaldo();
        double limiteCheque = conta.getCheque();
        double saldo_disponivel = saldo + limiteCheque;

        if (valor_boleto > saldo_disponivel) {
            System.out.println("Saldo indisponível para pagar o boleto.");
            return;
        }

        double novo_saldo = saldo - valor_boleto;
        conta.setSaldo(novo_saldo);

        System.out.println("Boleto pago com sucesso!");
        System.out.println("Saldo atual: " + formatoReal.format(conta.getSaldo()));
    }

    public void cobrarTaxaChequeEspecial() {
        double saldo = conta.getSaldo();
        if (saldo < 0) {
            double valorUsadoCheque = -saldo;
            double taxa = valorUsadoCheque * 0.20;
            if ((saldo - taxa) >= -conta.getCheque()) {
                conta.setSaldo(saldo - taxa);
                System.out.println("Taxa de cheque especial cobrada: " + formatoReal.format(taxa));
                System.out.println("Saldo após cobrança da taxa: " + formatoReal.format(conta.getSaldo()));
            } else {
                System.out.println("Saldo insuficiente para cobrança no momento.");
            }
        } else {
            System.out.println("Conta não está usando cheque especial. Nenhuma taxa cobrada.");
        }
    }
}
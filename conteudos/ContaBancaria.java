import java.util.Scanner;

public class ContaBancaria {

    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        Conta conta = new Conta();

        conta.setNome("Anna");
        conta.setTipoConta("Corrente");
        conta.setSaldo(1000.00);

        System.out.println("Escolha uma opção:");
        System.out.println("1 - Depositar");
        System.out.println("2 - Sacar");
        System.out.println("3 - Ver saldo");
        System.out.println("4 - Sair");

        int opcao = leitura.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Depositar");
                break;

            case 2:
                System.out.println("Sacar");
                break;

            case 3:
                System.out.println("Saldo: " + conta.getSaldo());
                break;

            default:
                System.out.println("Sair");
        }
    }
}
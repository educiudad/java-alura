import java.util.Scanner;
/* MINHA TENTATIVA
public class Projeto {
    public static void main(String[] args) {
        String nome = "Eduardo ciudad fihueredo";
        double saldo = 2000;
        System.out.println("===menu===");
        System.out.println("1 - consultar saldo");
        System.out.println("2 - receber valor");
        System.out.println("3 - transferir valor");
        System.out.println("4 - sair");

        Scanner leitura = new Scanner(System.in);
        int opcao = leitura.nextInt();

        if (opcao == 1) {
            System.out.println(saldo);
        } else if (opcao == 2) {
            double valorReceber = leitura.nextDouble();
            System.out.println(saldo + valorReceber);
        } else if (opcao == 3) {
            double valorTransferir = leitura.nextDouble();
            System.out.println(saldo - valorTransferir);
            if (valorTransferir > saldo) {
                System.out.println("vc nao tem dinheiro para fazer essa transferencia");
            }
        }
    }

}
*/

import java.util.Scanner;

public class Projeto {
    public static void main(String[] args) {

        String nome = "Eduardo Ciudad Figueredo";
        double saldo = 2000.0;

        Scanner leitura = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {

            System.out.println("=== MENU ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Receber valor");
            System.out.println("3 - Transferir valor");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = leitura.nextInt();

            if (opcao == 1) {
                System.out.println("Saldo atual: R$ " + saldo);

            } else if (opcao == 2) {
                System.out.print("Digite o valor a receber: ");
                double valorReceber = leitura.nextDouble();
                saldo += valorReceber;
                System.out.println("Novo saldo: R$ " + saldo);

            } else if (opcao == 3) {
                System.out.print("Digite o valor a transferir: ");
                double valorTransferir = leitura.nextDouble();

                if (valorTransferir > saldo) {
                    System.out.println("Você não tem saldo suficiente.");
                } else {
                    saldo -= valorTransferir;
                    System.out.println("Transferência realizada.");
                    System.out.println("Novo saldo: R$ " + saldo);
                }

            } else if (opcao == 4) {
                System.out.println("Saindo do sistema...");

            } else {
                System.out.println("Opção inválida!");
            }

            System.out.println(); // linha em branco
        }

        leitura.close();
    }
}
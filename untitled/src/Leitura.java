import java.util.Scanner;

public class Leitura {
   public static void main() {
       Scanner leitura = new Scanner(System.in);
       System.out.println("Digite o nome do filme:");
       String nomeFilme = leitura.nextLine();
       System.out.println("Digite o ano de lançamento do Filme:");
       int anoLancamento = (leitura.nextInt());
       System.out.println("Digite o nota do Filme:");
       double notaFilme = leitura.nextDouble();

       System.out.println(nomeFilme);
       System.out.println(anoLancamento);
       System.out.println(notaFilme);
    }
}

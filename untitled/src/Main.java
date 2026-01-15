import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Esse é o screen match");
        System.out.println("filme: Top gun: MAverick");

        int anoDeLancamento = 2022;

        System.out.println("Ano de lançamento:" + anoDeLancamento);
        boolean incluidoNoPLano = true;
        double notaDoFilme = 8.1;
        //Media calculada pelas 3 notas que eu inventei
        double media = (9.8 + 6.3 + 8.0) /3;
        System.out.println(media);
        String sinopse;
        sinopse = """
                Filme Top gun
                Filme de aventura com galã dos anos 80
                Muito Bom!
                Ano de lançamento
                """ + anoDeLancamento;


        System.out.println(sinopse);

        int classificacao;
        classificacao = (int) (media /2);
        System.out.println(classificacao);
    }
}

//desafios de conclusao de aula alura :
/*
class ConvercaoTemperatura {

    public static void main(String[] args) {
        double temperaturaCelsius = 28;
        double temperaturaFahrenheit = temperaturaCelsius * 1.8 + 32;
        temperaturaFahrenheit = (int) (temperaturaFahrenheit);
        System.out.println(temperaturaFahrenheit);
    }
}*/

class MediaNotas {
    public static void main(String[] args) {
        double nota1, nota2, media;
        nota1 = 5.70;
        nota2 = 7.20;
        media = (nota1 + nota2)/2;
        int media2 = (int) (media);
        System.out.println(media);

        char nomeAluno = 'A';
        String nomeDoAluno = "" + nomeAluno;
        System.out.println(nomeAluno);

        double precoProduto = 50;
        int quantidadeProdutos = 30;
        double total = precoProduto * quantidadeProdutos;
        System.out.println(total);
        double valorEmDolar = total / 4.94 ;
        System.out.println(valorEmDolar);


        double precoOriginal = 500;
        double precentualDeDesconto = 10;
        double valorDesconto = (precoOriginal * precentualDeDesconto) /100;
        double precoFinal = precoOriginal - valorDesconto;
        System.out.println(precoFinal);
    }

}



                                            /*EXERCICIOS DE CONDICIONAIS*/


/*class Numero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();

        if (numero >= 0) {
            System.out.println("Esse numero é positivo");
        }
        else {
            System.out.println("Esse numero é negativo");

            scanner.close();
        }
    }
}

class NumeroComparacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite dois numeros ");
        System.out.println("digito o primeiro numero:");
        int numero1 = scanner.nextInt();
        System.out.println("digito o segundo numero:");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.println("o primeiro numero é maior que o segundo");
        } else if (numero1 < numero2) {
            System.out.println("o primeiro numero é menor que o segundo");
        } else {
            System.out.println("esses numeros sao iguais");
        }
        scanner.close();
    }
}

class AreaPoligono {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===== MENU =====");
        System.out.println("1 - quadrado");
        System.out.println("2 - circulo");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();

        if (opcao == 1) {
            System.out.println("insira a medida do lado do quadrado");
            int medidaQuadrado = scanner.nextInt();
            double areaQuadrado = medidaQuadrado * medidaQuadrado;
            System.out.println(areaQuadrado);
        } else if (opcao == 2) {
            System.out.println("insira a medida do lado do circulo");
            int medidaCirculo = scanner.nextInt();
            double areaCiculo =  Math.PI * medidaCirculo * medidaCirculo;
            System.out.println(areaCiculo);
        }
        scanner.close();
    }
}

class Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int n = scanner.nextInt();

        System.out.println(n + " x 1 = " + (n * 1));
        System.out.println(n + " x 2 = " + (n * 2));
        System.out.println(n + " x 3 = " + (n * 3));
        System.out.println(n + " x 4 = " + (n * 4));
        System.out.println(n + " x 5 = " + (n * 5));
        System.out.println(n + " x 6 = " + (n * 6));
        System.out.println(n + " x 7 = " + (n * 7));
        System.out.println(n + " x 8 = " + (n * 8));
        System.out.println(n + " x 9 = " + (n * 9));
        System.out.println(n + " x 10 = " + (n * 10));

        scanner.close();
    }
}

class ParOuImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("par");

        }else  {
            System.out.println("impar");
        }
        scanner.close();
    }

}

 */
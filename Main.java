import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        Pessoa p = new Pessoa();
        System.out.println("Digite o peso:");
        p.peso = sc.nextDouble();
        System.out.println("Digite a altura:");
        p.altura = sc.nextDouble();

        Double res = calc.calcular(p);
        System.out.printf("Seu IMC é de %.2f%n",res);
        System.out.println(calc.classificar(res));

        sc.close();
    }
}

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var baseYear = 2026;
        var scanner = new Scanner(System.in);

        System.out.println("informe o seu nome: ");
        var name = scanner.nextLine();

        System.out.println("informe o seu ano de nascimento ");
        var year = scanner.nextInt();

        var idade = baseYear - year;

        System.out.printf("Olá, %s! Você tem %d anos.\n", name, idade);
        scanner.close();
    }
}

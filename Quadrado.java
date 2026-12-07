import java.util.Scanner;

public class Quadrado {
    
    public static void main(String[] args) throws Exception {
    
        var scanner = new Scanner(System.in);
        
        System.out.println("Informe o valor do lado do quadrado: ");
       var lado = scanner.nextInt(); 

        var area = lado * lado;

        System.out.printf("A área do quadrado é: %d\n", area);
        scanner.close();
    }
}

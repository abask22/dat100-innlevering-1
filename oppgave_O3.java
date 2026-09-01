import java.util.Scanner;

public class oppgave_O3 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int n;
        int fakultet = 1;


        System.out.print("Skriv inn et heltall (større enn 0): ");
        n = scanner.nextInt();

        while (n < 0){
            System.out.print("Tallet må være større enn 0, Skriv inn på nytt: ");
            n = scanner.nextInt();
        }

        for (int i = 1; i <= n; i++){
            fakultet *= i;
        }

        System.out.println(n + "! = " + fakultet);


        scanner.close();

    }
}

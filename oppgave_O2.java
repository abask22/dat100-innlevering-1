import java.util.Scanner;

public class oppgave_O2 {
    public static void main(String[] args){

      Scanner scanner = new Scanner(System.in);
        int student = 0;
        int antallStudenter = 10;




        for (int i = 1; i <= antallStudenter ; i++) {
          System.out.print("Skriv inn poengsum for student " + i + ": ");
          student = scanner.nextInt();


          while (student > 100 || student < 0) {
            System.out.print("ikke et gyldig poengsum for student " + i + ", skriv inn på nytt: ");
            student = scanner.nextInt();

          }

          if (student >= 90) {
            System.out.println("Student " + i + " har fått en A");
          } else if (student >= 80) {
            System.out.println("Student " + i + " har fått en B");
          } else if (student >= 60) {
            System.out.println("Student " + i + " har fått en C");
          } else if (student >= 50) {
            System.out.println("Student " + i + " har fått en D");
          } else if (student >= 40) {
            System.out.println("Student " + i + " har fått en E");
          } else {
            System.out.println("Student " + i + " har fått en F");
          }
        }

          scanner.close();


    }
}

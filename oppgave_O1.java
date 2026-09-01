import java.util.Scanner;

public class oppgave_O1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // variabler

        double bruttolønn = 0;
        double trinn1 = 1.7;
        double trinn2 = 4.0;
        double trinn3 = 13.7;
        double trinn4 = 16.8;
        double trinn5 = 17.8;
        double skatt;


        // spørre bruker hva bruttoinntekt er
        System.out.print("Skriv inn bruttoinntekten din: ");
        bruttolønn  = scanner.nextDouble();

        while (bruttolønn < 0){
            System.out.println("Du kan ikke ha inntekt under 0, skriv inn på nytt! ");
            System.out.print("Skriv inn bruttoinntekten din: ");
            bruttolønn  = scanner.nextDouble();
        }

        //regne og sjekke ut hvilken trinnskatt brukeren er på og print ut evt skatt

        if (bruttolønn <= 226100){
            System.out.println("Du skal ikke betale trinnskatt");

        } else if (bruttolønn > 226100 && bruttolønn <= 318300) {
            skatt = (bruttolønn - 226100) * trinn1 / 100.0;
            System.out.printf("Du er på Trinn 1 og må skatte %.2f Kr" , skatt);

        } else if (bruttolønn > 318300 && bruttolønn <= 725050) {
            skatt = (318300 - 226100) * trinn1 / 100.0 + (bruttolønn - 318300) * trinn2 / 100.0;
            System.out.printf("Du er på Trinn 2 og må skatte %.2f kr" , skatt);
        }
            else if (bruttolønn > 725050 && bruttolønn <= 980100) {
            skatt = (318300 - 226100) * trinn1 / 100.0 + (725050 - 318300) * trinn2 / 100.0 + (bruttolønn - 725050) * trinn3 / 100.0;
            System.out.printf("Du er på Trinn 3 og må skatte %.2f Kr" , skatt);
        }
            else if (bruttolønn > 980100 && bruttolønn <= 1467200) {
            skatt = (318300 - 226100) * trinn1 / 100.0 + (725050 - 318300) * trinn2 / 100.0 + (980100 - 725050) * trinn3 / 100.0 + (bruttolønn - 980100) * trinn4 / 100.0;
            System.out.printf("Du er på Trinn 4 og må skatte %.2f Kr" , skatt);

        } else {

            skatt = (318300 - 226100) * trinn1 / 100.0 + (725050 - 318300) * trinn2 / 100.0 + (980100 - 725050) * trinn3 / 100.0 + (1467200 - 980100) * trinn4 / 100.0 + (bruttolønn - 1467200) * trinn5 / 100.0;
            System.out.printf("Du er på Trinn 5 og må skatte %.2f Kr" ,skatt);
        }


        scanner.close();

    }
}

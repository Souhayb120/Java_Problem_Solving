import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main (String[] args){
        double calc = 0;
        Scanner test = new Scanner (System.in);
        System.out.println("Demander le nombre d’unités consommées : ");
        double nConsommees = test.nextDouble();
        if(nConsommees <= 100)
        {
            calc = nConsommees * 0.8;
        }else if(nConsommees <= 300 ){
            calc = (100 * 0.8)  + (nConsommees - 100) * 1.2;
        }else{
            calc = (100 * 0.8) + (200 * 1.2) + (nConsommees - 300) * 1.5;
        }
        double taxe = calc * 0.1;
        double total = taxe + calc;
        System.out.println(nConsommees);
        System.out.println(total);
        System.out.println(taxe);
    }

}

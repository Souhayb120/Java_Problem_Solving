import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main (String[] args){
        double calc;
        Scanner test = new Scanner (System.in);
        System.out.println("Demander le nombre d’unités consommées : ");
        double nConsommees = test.nextInt();
        if(nConsommees <= 100)
        {
            calc = nConsommees * 0.8;
        }else if(nConsommees <= 300 ){
            calc = (100 * 0.8) + (200 * 1.2) + (nConsommees - 300) * 1.2;
        }else{
            calc = (100 * 0.8) + (200 * 1.2) + (nConsommees - 300) * 1.5;
        }

    }
}

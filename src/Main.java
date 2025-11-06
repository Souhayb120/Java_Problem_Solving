import java.util.Arrays;
import java.util.Scanner;
/*
// Système de Facturation Électrique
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

// Roubot Navigateur 

public class Main {
    public static void main(String[] args) 
    {
    Scanner times = new Scanner (System.in);
    
    int countx = 0; 
    int county = 0; 
    
    System.out.println("how money commande you wanna do : ");
    int n = times.nextInt();
    
    String[] myNum  = new String[n];
    for(int i = 0 ; i < n; i++)
    {
          System.out.println("enter your commande : ");
           myNum[i] = times.next();
    }
    
    for(int i = 0 ; i < n; i++) {
    if(myNum[i].equals("UP"))
        {
        county++;
        }
    else if(myNum[i].equals("DOWN"))
        {
        county--;
        }
    else if(myNum[i].equals("RIGHT"))
         {
        countx++;
        }
    else if(myNum[i].equals("LEFT"))
        {
        countx--;
        }
    else
        {
        System.out.println("invalid input !! ");
    }
   
    }
         System.out.println(countx +","+county);
    }
    }

    // Plan de Répartition dans une Salle de Classe

     public class Main {
    public static void main(String[] args) 
    {
    Scanner s = new Scanner (System.in);
     System.out.println("Demander le nombre d'etudient : ");
     int nEtudients = s.nextInt();
     System.out.println("nombre de banc : ");
     int nBanc = s.nextInt();
   if(nBanc * 2 % nEtudients == 0)
   {
        System.out.println("bancs are enough for all the student ");
        for (int student = 1; student <= nEtudients; student++)
        {
            int bench = (student - 1) / 2 + 1;
            System.out.println(" Etudiant " + student + " -> Banc " + bench);
        }
       
   }else
   {
       System.out.println("bancs are not enough for all the student  " + nEtudients + " gonna stay without a chair !! ");
   }
        }
    }
*/

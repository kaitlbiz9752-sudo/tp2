package EX6;

import java.util.Scanner;

public class ex6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Entrez le nombre d'éléments : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

       
        int maxCurrent = t[0];  
        int maxGlobal = t[0];   

        for (int i = 1; i < n; i++) {
            maxCurrent = Math.max(t[i], maxCurrent + t[i]); 
            maxGlobal = Math.max(maxGlobal, maxCurrent);    
        }

        System.out.println("Somme maximale d'une sous-suite contiguë : " + maxGlobal);

        sc.close();
    }
}


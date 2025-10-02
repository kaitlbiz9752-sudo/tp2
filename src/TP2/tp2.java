package TP2;

import java.util.Scanner;

public class tp2 {
	
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	      
	        System.out.print("Entrez le nombre d'éléments (≤1000) : ");
	        int n = sc.nextInt();

	        int[] t = new int[n];

	      
	        for (int i = 0; i < n; i++) {
	            System.out.print("t[" + i + "] = ");
	            t[i] = sc.nextInt();
	        }

	       
	        int maxLength = 1; 
	        int currentLength = 1;

	        for (int i = 1; i < n; i++) {
	            if (t[i] > t[i - 1]) {
	                currentLength++;
	            } else {
	                currentLength = 1; 
	            }
	            if (currentLength > maxLength) {
	                maxLength = currentLength;
	            }
	        }

	        
	        System.out.println("La longueur de la plus longue sous-suite strictement croissante est : " + maxLength);

	        sc.close();
	    }

}

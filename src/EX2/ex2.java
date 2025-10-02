package EX2;

import java.util.Scanner;

public class ex2 {
	
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez le nombre d'éléments : ");
	        int n = sc.nextInt();
	        int[] t = new int[n];

	        System.out.println("Entrez les éléments du tableau :");
	        for (int i = 0; i < n; i++) {
	            t[i] = sc.nextInt();
	        }

	       
	        int[] maxLeft = new int[n];
	        maxLeft[0] = Integer.MIN_VALUE; // pas d’élément à gauche
	        for (int i = 1; i < n; i++) {
	            maxLeft[i] = Math.max(maxLeft[i - 1], t[i - 1]);
	        }

	        
	        int[] minRight = new int[n];
	        minRight[n - 1] = Integer.MAX_VALUE; // pas d’élément à droite
	        for (int i = n - 2; i >= 0; i--) {
	            minRight[i] = Math.min(minRight[i + 1], t[i + 1]);
	        }

	        System.out.println("Pivots :");
	        for (int i = 0; i < n; i++) {
	            if (t[i] >= maxLeft[i] && t[i] <= minRight[i]) {
	                System.out.println(t[i]);
	            }
	        }

	        sc.close();
	    }
	       
	    }

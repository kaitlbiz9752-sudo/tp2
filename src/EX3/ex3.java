package EX3;

import java.util.Scanner;

public class ex3 {
	
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        System.out.print("Entrez la valeur de n : ");
	        int n = sc.nextInt();

	        int[][] matrice = new int[n][n];

	        int val = 1; 
	        int top = 0, bottom = n - 1, left = 0, right = n - 1;

	        while (val <= n * n) {
	           
	            for (int i = left; i <= right && val <= n * n; i++) {
	                matrice[top][i] = val++;
	            }
	            top++;

	            
	            for (int i = top; i <= bottom && val <= n * n; i++) {
	                matrice[i][right] = val++;
	            }
	            right--;

	          
	            for (int i = right; i >= left && val <= n * n; i--) {
	                matrice[bottom][i] = val++;
	            }
	            bottom--;

	           
	            for (int i = bottom; i >= top && val <= n * n; i--) {
	                matrice[i][left] = val++;
	            }
	            left++;
	        }

	     
	        System.out.println("Matrice spirale :");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                System.out.print(matrice[i][j] + " ");
	            }
	            System.out.println();
	        }

	        sc.close();
	    }

}

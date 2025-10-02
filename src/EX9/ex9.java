package EX9;

import java.util.Scanner;

public class ex9 {

    
    public static int diagonalDifference(int[][] mat) {
        int n = mat.length;
        int sumPrincipal = 0;
        int sumSecondaire = 0;

        for (int i = 0; i < n; i++) {
            sumPrincipal += mat[i][i];           
            sumSecondaire += mat[i][n - 1 - i]; 
        }

        return Math.abs(sumPrincipal - sumSecondaire);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de la matrice n : ");
        int n = sc.nextInt();

        int[][] matrice = new int[n][n];

        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matrice[i][j] = sc.nextInt();

        int difference = diagonalDifference(matrice);
        System.out.println("Valeur absolue de la différence des diagonales : " + difference);

        sc.close();
    }
}


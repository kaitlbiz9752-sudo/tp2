package EX4;

import java.util.Scanner;

public class ex4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nombre de lignes : ");
        int lignes = sc.nextInt();
        System.out.print("Entrez le nombre de colonnes : ");
        int colonnes = sc.nextInt();

        int[][] matrice = new int[lignes][colonnes];
        System.out.println("Entrez les éléments (0 ou 1) :");
        for (int i = 0; i < lignes; i++)
            for (int j = 0; j < colonnes; j++)
                matrice[i][j] = sc.nextInt();

        int maxArea = 0, topX = -1, topY = -1, botX = -1, botY = -1;

        for (int i1 = 0; i1 < lignes; i1++) {
            for (int j1 = 0; j1 < colonnes; j1++) {
                if (matrice[i1][j1] == 1) {
                    for (int i2 = i1; i2 < lignes; i2++) {
                        for (int j2 = j1; j2 < colonnes; j2++) {
                            boolean allOnes = true;
                            for (int x = i1; x <= i2 && allOnes; x++)
                                for (int y = j1; y <= j2; y++)
                                    if (matrice[x][y] != 1) {
                                        allOnes = false;
                                        break;
                                    }
                            int area = (i2 - i1 + 1) * (j2 - j1 + 1);
                            if (allOnes && area > maxArea) {
                                maxArea = area;
                                topX = i1; topY = j1; botX = i2; botY = j2;
                            }
                        }
                    }
                }
            }
        }

        if (maxArea > 0) {
            System.out.println("Plus grand rectangle de 1 :");
            System.out.println("Coin supérieur gauche : (" + topX + "," + topY + ")");
            System.out.println("Coin inférieur droit : (" + botX + "," + botY + ")");
            System.out.println("Surface : " + maxArea);
        } else {
            System.out.println("Aucun rectangle de 1 trouvé.");
        }

        sc.close();
    }
}


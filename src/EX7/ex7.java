package EX7;

import java.util.Scanner;

public class ex7 {

   
    public static int findMajority(int[] t) {
        int n = t.length;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (t[j] == t[i]) {
                    count++;
                }
            }
            if (count > n / 2) {
                return t[i];
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nombre d'éléments : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int major = findMajority(t);
        if (major != -1) {
            System.out.println("L'élément majoritaire est : " + major);
        } else {
            System.out.println("Aucun élément majoritaire.");
        }

        sc.close();
    }
}


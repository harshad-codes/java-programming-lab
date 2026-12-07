import java.util.Scanner;

public class emp {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter size of entry array: ");
        int ensize = s.nextInt();

        System.out.print("Enter size of exit array: ");
        int exsize = s.nextInt();

        int en[] = new int[ensize];
        int ex[] = new int[exsize];
        int mi[] = new int[ensize + exsize];

        System.out.println("Enter ID(s) for entry:");
        for (int i = 0; i < ensize; i++) {
            en[i] = s.nextInt();
        }

        System.out.println("Enter ID(s) for exit:");
        for (int i = 0; i < exsize; i++) {
            ex[i] = s.nextInt();
        }

        int k = 0;

        // IDs present in entry but not in exit
        for (int i = 0; i < ensize; i++) {
            boolean found = false;

            for (int j = 0; j < exsize; j++) {
                if (en[i] == ex[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                mi[k++] = en[i];
            }
        }

        // IDs present in exit but not in entry
        for (int i = 0; i < exsize; i++) {
            boolean found = false;

            for (int j = 0; j < ensize; j++) {
                if (ex[i] == en[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                mi[k++] = ex[i];
            }
        }

        System.out.println("\nMissing ID(s) stored in third array:");
        for (int i = 0; i < k; i++) {
            System.out.print(mi[i] + " ");
        }

        System.out.println("\n\nDETAILS:");

        // Employee missed exit scan
        for (int i = 0; i < ensize; i++) {
            for (int j = 0; j < k; j++) {
                if (en[i] == mi[j]) {
                    System.out.println("ID " + en[i] + " : Employee missed EXIT scan.");
                }
            }
        }

        // Employee missed entry scan
        for (int i = 0; i < exsize; i++) {
            for (int j = 0; j < k; j++) {
                if (ex[i] == mi[j]) {
                    System.out.println("ID " + ex[i] + " : Employee missed ENTRY scan.");
                }
            }
        }
        s.close();
    }
}
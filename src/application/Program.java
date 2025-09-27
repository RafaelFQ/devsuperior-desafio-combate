package application;

import entities.Champion;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite os dados do primeiro campeão: ");
        System.out.print("Nome: ");
        String nameA = sc.nextLine();
        System.out.print("Vida inicial: ");
        int lifeA = sc.nextInt();
        System.out.print("Ataque: ");
        int attackA = sc.nextInt();
        System.out.print("Armadura: ");
        int armorA = sc.nextInt();

        Champion campeaoA = new Champion(nameA, lifeA, attackA, armorA);

        sc.nextLine();

        System.out.println();
        System.out.println("Digite os dados do segundo campeão: ");
        System.out.print("Nome: ");
        String nameB = sc.nextLine();
        System.out.print("Vida inicial: ");
        int lifeB = sc.nextInt();
        System.out.print("Ataque: ");
        int attackB = sc.nextInt();
        System.out.print("Armadura: ");
        int armorB = sc.nextInt();

        Champion campeaoB = new Champion(nameB, lifeB, attackB, armorB);

        System.out.println();
        System.out.print("Quantos turnos você deseja executar? ");
        int N = sc.nextInt();
        System.out.println();

        for(int i = 1; i <= N; i++){

            campeaoA.takeDamage(campeaoB);
            campeaoB.takeDamage(campeaoA);

            System.out.printf("Resultado do turno %d:%n", i + 1);
            System.out.println(campeaoA.status());
            System.out.println(campeaoB.status());
            System.out.println();

            if (campeaoA.getLife() == 0 || campeaoB.getLife() == 0) {
                break;
            }
        }

        System.out.println("FIM DO COMBATE");

        sc.close();
    }

}

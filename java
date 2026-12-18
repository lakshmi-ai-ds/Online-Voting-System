import java.util.Scanner;

public class OnlineVoting {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int candidate1 = 0;
        int candidate2 = 0;
        int candidate3 = 0;
        int choice;

        System.out.println("===== ONLINE VOTING SYSTEM =====");

        System.out.print("Enter number of voters: ");
        int voters = sc.nextInt();

        for (int i = 1; i <= voters; i++) {

            System.out.println("\nVoter " + i);

            System.out.println("1. Candidate A");
            System.out.println("2. Candidate B");
            System.out.println("3. Candidate C");

            System.out.print("Enter your vote: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    candidate1++;
                    System.out.println("Vote submitted to Candidate A");
                    break;

                case 2:
                    candidate2++;
                    System.out.println("Vote submitted to Candidate B");
                    break;

                case 3:
                    candidate3++;
                    System.out.println("Vote submitted to Candidate C");
                    break;

                default:
                    System.out.println("Invalid vote!");
            }
        }

        System.out.println("\n===== VOTING RESULTS =====");

        System.out.println("Candidate A: " + candidate1);
        System.out.println("Candidate B: " + candidate2);
        System.out.println("Candidate C: " + candidate3);

        if (candidate1 > candidate2 &&
            candidate1 > candidate3) {
            System.out.println("Winner: Candidate A");
        }
        else if (candidate2 > candidate1 &&
                 candidate2 > candidate3) {
            System.out.println("Winner: Candidate B");
        }
        else if (candidate3 > candidate1 &&
                 candidate3 > candidate2) {
            System.out.println("Winner: Candidate C");
        }
        else {
            System.out.println("Result: Tie or no valid votes");
        }

        sc.close();
    }
}

import java.util.Scanner;

public class OnlineVoting {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int candidate1 = 0;
        int candidate2 = 0;
        int candidate3 = 0;
        int choice;

        System.out.println("===== ONLINE VOTING SYSTEM =====");

        System.out.print("Enter number of voters: ");
        int voters = sc.nextInt();

        for (int i = 1; i <= voters; i++) {

            System.out.println("\nVoter " + i);

            System.out.println("1. Candidate A");
            System.out.println("2. Candidate B");
            System.out.println("3. Candidate C");

            System.out.print("Enter your vote: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    candidate1++;
                    System.out.println("Vote submitted to Candidate A");
                    break;

                case 2:
                    candidate2++;
                    System.out.println("Vote submitted to Candidate B");
                    break;

                case 3:
                    candidate3++;
                    System.out.println("Vote submitted to Candidate C");
                    break;

                default:
                    System.out.println("Invalid vote!");
            }
        }

        System.out.println("\n===== VOTING RESULTS =====");

        System.out.println("Candidate A: " + candidate1);
        System.out.println("Candidate B: " + candidate2);
        System.out.println("Candidate C: " + candidate3);

        if (candidate1 > candidate2 &&
            candidate1 > candidate3) {
            System.out.println("Winner: Candidate A");
        }
        else if (candidate2 > candidate1 &&
                 candidate2 > candidate3) {
            System.out.println("Winner: Candidate B");
        }
        else if (candidate3 > candidate1 &&
                 candidate3 > candidate2) {
            System.out.println("Winner: Candidate C");
        }
        else {
            System.out.println("Result: Tie or no valid votes");
        }

        sc.close();
    }
}

import java.util.Scanner;

public class CodingPracticeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] problemId = new int[100];
        String[] problemName = new String[100];
        String[] difficulty = new String[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== CODING PRACTICE TRACKER =====");
            System.out.println("1. Add Problem");
            System.out.println("2. View Problems");
            System.out.println("3. Search Problem");
            System.out.println("4. Update Difficulty");
            System.out.println("5. Delete Problem");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            if(choice == 1) {

                System.out.print("Enter Problem ID : ");
                problemId[count] = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Problem Name : ");
                problemName[count] = sc.nextLine();

                System.out.print("Enter Difficulty (Easy/Medium/Hard) : ");
                difficulty[count] = sc.nextLine();

                count = count + 1;

                System.out.println("Problem Added Successfully");
            }

            else if(choice == 2) {

                if(count == 0) {

                    System.out.println("No Problems Added");

                } else {

                    for(int i = 0; i < count; i++) {

                        System.out.println("---------------------");
                        System.out.println("Problem ID : " + problemId[i]);
                        System.out.println("Problem Name : " + problemName[i]);
                        System.out.println("Difficulty : " + difficulty[i]);
                    }
                }
            }

            else if(choice == 3) {

                System.out.print("Enter Problem ID : ");
                int searchId = sc.nextInt();

                int found = 0;

                for(int i = 0; i < count; i++) {

                    if(problemId[i] == searchId) {

                        System.out.println("Problem ID : " + problemId[i]);
                        System.out.println("Problem Name : " + problemName[i]);
                        System.out.println("Difficulty : " + difficulty[i]);

                        found = 1;
                    }
                }

                if(found == 0) {

                    System.out.println("Problem Not Found");
                }
            }

            else if(choice == 4) {

                System.out.print("Enter Problem ID : ");
                int updateId = sc.nextInt();
                sc.nextLine();

                int found = 0;

                for(int i = 0; i < count; i++) {

                    if(problemId[i] == updateId) {

                        System.out.print("Enter New Difficulty : ");
                        difficulty[i] = sc.nextLine();

                        System.out.println("Difficulty Updated");

                        found = 1;
                    }
                }

                if(found == 0) {

                    System.out.println("Problem Not Found");
                }
            }

            else if(choice == 5) {

                System.out.print("Enter Problem ID : ");
                int deleteId = sc.nextInt();

                int position = -1;

                for(int i = 0; i < count; i++) {

                    if(problemId[i] == deleteId) {

                        position = i;
                    }
                }

                if(position == -1) {

                    System.out.println("Problem Not Found");

                } else {

                    for(int i = position; i < count - 1; i++) {

                        problemId[i] = problemId[i + 1];
                        problemName[i] = problemName[i + 1];
                        difficulty[i] = difficulty[i + 1];
                    }

                    count = count - 1;

                    System.out.println("Problem Deleted");
                }
            }

        } while(choice != 6);

        System.out.println("Thank You");
    }
}
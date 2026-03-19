package bot;

import java.util.Scanner;

public class SimpleBot {
    final static Scanner scanner = new Scanner(System.in); // Do not change this line

    public static void main(String[] args) {
        greet("ManisBot", "2026"); // change it as you need
        remindName();
        guessAge();
        count();
        test();

    }
    // Function that greets users, according to the names they have provided
    static void greet(String assistantName, String birthYear) {
        System.out.println("Hello! My name is " + assistantName + ".");
        System.out.println("I was created in " + birthYear + ".");
        System.out.println("Please, remind me your name.");
    }
   // A function to  get the user's name that will be userd by manisbot to greet them
    static void remindName() {
        String name = scanner.nextLine();
        System.out.println("What a great name you have, " + name + "!");
    }

    /**CHINESE REMINDER THEOREM
     * This is te formula I used here to calculate the age of the user
     * by  getting the reminders of their actual ages divdierd by /3,5,7
     * and follow the following pattern:
     * age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105
     */
    static void guessAge() {
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int rem3 = scanner.nextInt();
        int rem5 = scanner.nextInt();
        int rem7 = scanner.nextInt();
        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");
    }

    static void count() {
        System.out.println("Now I will prove to you that I can count to any number you want.");
        int num = scanner.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.printf("%d!\n", i);
        }
    }


    static void test() {

        System.out.println("Let's test your programming knowledge.");
        System.out.println("What is a the use of dependency injection ?");
        System.out.println("1. To make classes dependent on others.");
        System.out.println("2. To add annotations of fields.");
        System.out.println("3. To implement loose coupling and lessen dependency");
        System.out.println("4. No answer");
        int choice = scanner.nextInt();

        while (choice != 3){
            System.out.println("Please,try again.");
            choice = scanner.nextInt();
        }
        if (choice == 3){
            /*calling end method to print the congratulatory message
            since the right answer has been chosen
            */
            end();
        }

    }
    //
    static void end() {
        System.out.println("Congratulations, have a nice day!"); // Do not change this text
    }
}

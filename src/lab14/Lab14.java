package lab14;

import lab14.task1.Task1;
import lab14.task2.Task2;

public final class Lab14 {
    private Lab14() {
    }

    public static void main(String[] args) {
        Task1.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task2.run();
    }
}
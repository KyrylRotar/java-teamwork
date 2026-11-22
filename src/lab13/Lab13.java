package lab13;

import lab13.task1.Task1;
import lab13.task2.Task2;

public final class Lab13 {
    private Lab13() {
    }

    public static void main(String[] args) {
        Task1.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task2.run();
    }
}
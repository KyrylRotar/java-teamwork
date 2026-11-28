package lab15;

import lab15.task1.Task1;
import lab15.task2.Task2;
import lab15.task3.Task3;

public final class Lab15 {
    private Lab15() {
    }

    public static void main(String[] args) {
        Task1.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task2.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task3.run();
    }
}

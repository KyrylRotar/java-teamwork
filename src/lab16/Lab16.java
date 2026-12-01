package lab16;

import lab16.task1.Task1;
import lab16.task2.Task2;
import lab16.task3.Task3;

public final class Lab16 {
    private Lab16() {
    }

    public static void main(String[] args) {
        Task1.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task2.run();
        System.out.println("\n" + "=".repeat(70) + "\n");
        Task3.run();
    }
}
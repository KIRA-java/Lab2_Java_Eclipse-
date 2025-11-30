package SZ;

import java.util.Scanner;

public class SZ_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        
        if (number >= 5 && number <= 10) {
            System.out.println("Число " + number + " находится в диапазоне [5, 10]");
        } else {
            System.out.println("Число " + number + " находится вне диапазона [5, 10]");
        }
        
        scanner.close();
    }
}

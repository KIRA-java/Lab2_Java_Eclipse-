package SZ;

import java.util.Scanner;

public class SZ_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        
        if (number % 5 == 2 && number % 7 == 1) {
            System.out.println("Число " + number + " удовлетворяет условиям");
            System.out.println("При делении на 5 остаток: " + (number % 5));
            System.out.println("При делении на 7 остаток: " + (number % 7));
        } else {
            System.out.println("Число " + number + " не удовлетворяет условиям");
            System.out.println("При делении на 5 остаток: " + (number % 5));
            System.out.println("При делении на 7 остаток: " + (number % 7));
        }
        
        scanner.close();
    }
}

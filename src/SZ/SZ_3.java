package SZ;

import java.util.Scanner;

public class SZ_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        
        if (number % 4 == 0 && number >= 10) {
            System.out.println("Число " + number + " удовлетворяет условиям");
            System.out.println("Делится на 4: ДА");
            System.out.println("Больше или равно 10: ДА");
        } else {
            System.out.println("Число " + number + " не удовлетворяет условиям");
            if (number % 4 != 0) {
                System.out.println("Не делится на 4");
            }
            if (number < 10) {
                System.out.println("Меньше 10");
            }
        }
        
        scanner.close();
    }
}

package SZ;

import java.util.Scanner;

public class SZ_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        
        int absNumber = Math.abs(number);
        int thousandsDigit = (absNumber / 1000) % 10;
        
        System.out.println("В числе " + number + " разряд тысяч содержит цифру: " + thousandsDigit);
        
        if (absNumber < 1000) {
            System.out.println("(Число меньше 1000, поэтому цифра тысяч равна 0)");
        }
        
        scanner.close();
    }
}

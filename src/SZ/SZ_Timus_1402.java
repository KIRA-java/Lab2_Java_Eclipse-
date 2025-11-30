package SZ;

public class SZ_Timus_1402 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        int N = scanner.nextInt();
        
        // Подсчитываем количество коктейлей
        long count = 0;
        
        // Для каждого размера коктейля от 2 до N компонентов
        for (int k = 2; k <= N; k++) {
            // Считаем упорядоченные выборки (перестановки) из N по k
            // P(N, k) = N! / (N-k)!
            long permutations = factorial(N) / factorial(N - k);
            count += permutations;
        }
        
        System.out.println(count);
        
        scanner.close();
    }
    
    private static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

package SZ;

public class SZ_Timus_1400 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        int N = scanner.nextInt();
        int M = scanner.nextInt();
        
        int rows = (N + M - 1) / M;
        
        double minMean = Double.MAX_VALUE;
        int bestStartRow = 0;
        int bestStartCol = 0;
        
        // Пробуем все возможные стартовые позиции
        for (int startRow = 0; startRow < rows; startRow++) {
            for (int startCol = 0; startCol < M; startCol++) {
                if (startRow == rows - 1 && startCol >= (N % M == 0 ? M : N % M)) {
                    continue;
                }
                
                double totalDist = 0;
                
                for (int idx = 0; idx < N; idx++) {
                    int row = idx / M;
                    int col = idx % M;
                    
                    int verticalDist = Math.abs(row - startRow);
                    verticalDist = Math.min(verticalDist, rows - verticalDist);
                    
                    int horizontalDist = Math.abs(col - startCol);
                    horizontalDist = Math.min(horizontalDist, M - horizontalDist);
                    
                    int dist = verticalDist + horizontalDist;
                    totalDist += dist;
                }
                
                double mean = totalDist / N;
                
                if (mean < minMean) {
                    minMean = mean;
                    bestStartRow = startRow;
                    bestStartCol = startCol;
                }
            }
        }
        
        System.out.printf("Mean = %.2f\n", minMean);
        
        for (int idx = 0; idx < N; idx++) {
            if (idx > 0 && idx % M == 0) {
                System.out.println();
            }
            
            int row = idx / M;
            int col = idx % M;
            
            int verticalDist = Math.abs(row - bestStartRow);
            verticalDist = Math.min(verticalDist, rows - verticalDist);
            
            int horizontalDist = Math.abs(col - bestStartCol);
            horizontalDist = Math.min(horizontalDist, M - horizontalDist);
            
            int dist = verticalDist + horizontalDist;
            System.out.print(dist);
            
            if ((idx + 1) % M != 0 && idx < N - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        
        scanner.close();
    }
}

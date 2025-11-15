import java.util.*;

public class BrideHunt {

    public static void main(String[] args) {
        int r = 2;
        int c = 9;
        int[][] a = {
            {1, 0, 1, 1, 0, 1, 1, 1, 1},
            {0, 0, 0, 1, 0, 1, 0, 0, 1}
        };

        int maxCount = 0;
        int pr = -1, pc = -1;
        int minDist = Integer.MAX_VALUE;

        System.out.println("r=" + r + " c=" + c);
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        // 8 directions
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        // Find the bride position with the maximum number of adjacent '1's
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (a[i][j] == 1) {
                    int q = 0;

                    for (int k = 0; k < 8; k++) {
                        int ni = i + dx[k];
                        int nj = j + dy[k];

                        if (ni >= 0 && ni < r && nj >= 0 && nj < c && a[ni][nj] == 1)
                            q++;
                    }

                    int dist = Math.abs(1 - i) + Math.abs(1 - j);

                    if (q > maxCount || (q == maxCount && dist < minDist)) {
                        maxCount = q;
                        pr = i;
                        pc = j;
                        minDist = dist;
                    }
                }
            }
        }

        System.out.println("Best bride position: (" + pr + ", " + pc + ")");
        System.out.println("Adjacent 1's count: " + maxCount);
        System.out.println("Minimum distance: " + minDist);
    }
}

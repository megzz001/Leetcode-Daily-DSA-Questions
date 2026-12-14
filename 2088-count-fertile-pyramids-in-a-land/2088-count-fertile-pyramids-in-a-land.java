class Solution {
    int count(int[][] grid, int m, int n) {
        int[][] prefix = new int[m][n];
        for(int i=0;i<m;i++) {
            prefix[i][0] = grid[i][0];
            for(int j=1;j<n;j++) {
                if(grid[i][j] == 1)
                    prefix[i][j] = 1 + prefix[i][j-1];
            }
        }
        // System.out.println(Arrays.deepToString(prefix));
        int[][] dp = new int[m][n];
        for(int j=0;j<n;j++) {
            if(grid[0][j] == 1)
                dp[0][j] = 1;
        }
        for(int i=1;i<m;i++) {
            for(int j=1;j<n-1;j++) {
                if(grid[i][j] == 0)
                    continue;
                
                // check if (i,j) is a cell in line below of the apex
                if(dp[i-1][j] > 0) {
                    int currBaseLen = 2 + dp[i-1][j];
                    int currBaseEnd = j+1+dp[i-1][j]/2;
                    // see if we can form a pyramid of currBaseLen (apex)
                    if(currBaseEnd < n && prefix[i][currBaseEnd] >= currBaseLen)
                        dp[i][j] = currBaseLen;
                    // else, start a dp[i-1][j]-2,dp[i-1][j]-4,..... height pyramid at base (i,j) see if it can be formed
                    else {
                        // binary search largest odd base in [1, dp[i-1][j]-2]
                        int maxBase = dp[i-1][j]-2;
                        int low = 0, high = (maxBase - 1) / 2;
                        int best = -1;
                        while(low <= high) {
                            int mid = low + (high-low)/2;
                            int base = 2*mid + 1; // odd bases: 1,3,5,...
                            currBaseLen = 2 + base;
                            currBaseEnd = j + 1 + base / 2;
                            if (currBaseEnd < n && prefix[i][currBaseEnd] >= currBaseLen) {
                                best = currBaseLen;
                                low = mid + 1;
                            }
                            else {
                                high = mid - 1;
                            }
                        }
                        dp[i][j] = best != -1 ? best : 1;
                    }
                }
                // start a new apex at (i,j)
                else {
                    dp[i][j] = 1;
                }
            }
        }
        // System.out.println(Arrays.deepToString(dp));
        int pyramids = 0;
        for(int i=1;i<m;i++) {
            for(int j=1;j<n-1;j++) {
                // for pyramid of height '5', there will be 2 pyramids within it of heights 3 and 5 each
                if(dp[i][j] > 1)
                    pyramids += dp[i][j]/2;
            }
        }
        return pyramids;
    }
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        if((m < 3 && n < 3) || m == 1 || n == 1)
            return 0;
        
        int pyramids = count(grid,m,n);
        // reverse the grid
        int i1 = 0, i2 = m-1;
        while(i1 < i2) {
            for(int j=0;j<n;j++) {
                int temp = grid[i1][j];
                grid[i1][j] = grid[i2][j];
                grid[i2][j] = temp;
            }
            i1++;
            i2--;
        }
        int inversePyramids = count(grid,m,n);
        return pyramids + inversePyramids;
    }
}
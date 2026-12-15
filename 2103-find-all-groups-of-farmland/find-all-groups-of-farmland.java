class Solution {
    int r2;
    int c2;
    boolean[][] visited;

    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> farmland = new ArrayList<>();
        visited = new boolean[land.length][land[0].length];

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {
                if (land[i][j] == 1 && visited[i][j] == false) {
                    int r1 = i;
                    int c1 = j;
                    r2 = i;
                    c2 = j;

                    helper(land, i, j);

                    int[] coordinates = new int[] { r1, c1, r2, c2 };
                    farmland.add(coordinates);
                }
            }
        }

        if (farmland.size() == 0)
            return new int[0][0];

        int[][] res = new int[farmland.size()][4];

        for (int i = 0; i < farmland.size(); i++) {
            int[] coordinates = farmland.get(i);

            for (int j = 0; j < coordinates.length; j++) {
                res[i][j] = coordinates[j];
            }
        }

        return res;
    }

    void helper(int[][] land, int i, int j) {
        if (i < 0 || i == land.length || j < 0 ||
            j == land[0].length || land[i][j] == 0 ||
            visited[i][j] == true)
            return;

        visited[i][j] = true;

        if (i > r2 || j > c2) {
            r2 = i;
            c2 = j;
        }
        
        helper(land, i + 1, j);
        helper(land, i - 1, j);
        helper(land, i, j + 1);
        helper(land, i, j - 1);
    }
}
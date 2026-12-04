class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        Set<Integer> set = new HashSet<>();
        int n = grid.length;
        int[] res = new int[2];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(set.contains(grid[i][j])){
                    res[0] = grid[i][j];
                }
                else{
                    set.add(grid[i][j]);
                }
            }
        }
        int mis = 0;
        for(int i = 1; i <= set.size() + 1; i++){
            mis ^= i;
        }
        for(int i : set){
            mis ^= i;
        }
        res[1] =  mis;

        return res;
    }
}
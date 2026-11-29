class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;
        for(int startRow = 0; startRow < rows; startRow++){
            int[] compressed = new int[cols];

            for(int endRow = startRow; endRow < rows; endRow++){

                for(int col = 0; col < cols; col++){
                    compressed[col] += matrix[endRow][col];
                }
                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);

                int prefixSum = 0;

                for(int num : compressed){
                    prefixSum += num;
                    Integer prev = set.ceiling(prefixSum - k);

                    if(prev != null){
                        maxSum = Math.max(maxSum, prefixSum - prev);
                    }
                    set.add(prefixSum);
                }
                if (maxSum == k) {
                    return k;
                }
            }

        }
        return maxSum;
    }
}
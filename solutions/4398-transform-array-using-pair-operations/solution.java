class Solution {
    public boolean canTransform(int[] source, int[] target) {
        long srcSum=0;
        long targetSum =0;
        
        for(int i=0;i<source.length;i++) {
            srcSum += source[i];
            targetSum += target[i];
        }
        if(srcSum == targetSum) return true;
        return false;
    }
}

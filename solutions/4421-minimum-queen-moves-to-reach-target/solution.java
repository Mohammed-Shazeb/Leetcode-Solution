class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int sr = source[0];
        int sc = source[1];

        int tr = target[0];
        int tc = target[1];

        if(sr == tr && sc == tc) return 0;
        else if(sr+sc == tr+tc || (sr == tr || sc == tc) || (tc-sc == tr-sr)) return 1;
        else return 2;

    }
}

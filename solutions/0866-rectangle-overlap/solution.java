class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        int x1 = rec1[0];
        int y1 = rec1[1];
        int x2 = rec1[2];
        int y2 = rec1[3];

        int x3 = rec2[0];
        int y3 = rec2[1];
        int x4 = rec2[2];
        int y4 = rec2[3];

        // top side
        if(y3>=y2) return false;

        // bottom side
        if(y4<=y1) return false;

        // left side
        if(x4<=x1) return false; 

        // right side
        if(x3>=x2) return false;


        return true;
    }
}

class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        if (yCenter > y2 && yCenter - y2 > radius)
            return false; // top
        else if (yCenter < y1 && y1 - yCenter > radius)
            return false; // bottom
        else if (xCenter < x1 && x1 - xCenter > radius)
            return false; // left
        else if (xCenter > x2 && xCenter - x2 > radius)
            return false; // right

        if ((xCenter < x1 || xCenter > x2) &&
            (yCenter < y1 || yCenter > y2)) {
            double distance1 = Math.sqrt(
                    Math.pow(xCenter - x1, 2) + Math.pow(yCenter - y1, 2));

            double distance2 = Math.sqrt(
                    Math.pow(xCenter - x1, 2) + Math.pow(yCenter - y2, 2));

            double distance3 = Math.sqrt(
                    Math.pow(xCenter - x2, 2) + Math.pow(yCenter - y1, 2));

            double distance4 = Math.sqrt(
                    Math.pow(xCenter - x2, 2) + Math.pow(yCenter - y2, 2));

            if (distance1 > radius &&
                    distance2 > radius &&
                    distance3 > radius &&
                    distance4 > radius) {
                return false;
            }
        }

        return true;
    }
}

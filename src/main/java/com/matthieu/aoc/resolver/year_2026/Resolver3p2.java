package com.matthieu.aoc.resolver.year_2026;

public class Resolver3p2 extends Resolver3p1 {

    @Override 
    protected int countRectangle(int x, int y) {
        int count = 0;

        for(int vx = 1; x + vx <= this.map.getMaxX(); vx++) {
            for( int vy = 0; y + vy <= this.map.getMaxY(); vy++) {
                if(!isOutOfMap(x, y, vx, vy) && isRotatedSquare(x, y, vx, vy)) {
                    count++;
                }
            }
        }

        return count;
    }

    protected boolean isOutOfMap(int x, int y, int vx, int vy) {
        return map.isOut(x, y) ||
                map.isOut(x + vx, y + vy) ||
                map.isOut(x + vx - vy, y + vx + vy) ||
                map.isOut(x - vy, y + vx);
    }

    protected boolean isRotatedSquare(int x, int y, int vx, int vy) {
        return map.get(x, y) == '#' &&
                map.get(x + vx, y + vy) == '#' &&
                map.get(x + vx - vy, y + vx + vy) == '#' &&
                map.get(x - vy, y + vx) == '#';
    }
}

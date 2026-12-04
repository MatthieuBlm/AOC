package com.matthieu.aoc.resolver.year_2026;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.matrix.CharMatrix;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver3p1 implements Resolver {

    protected CharMatrix map;
    protected int squareCount;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.map = new CharMatrix(values);
    }

    @Override
    public boolean solve() throws Exception {

        this.map.forEach((x, y, value) -> {
            if(value == '#' && x < map.getMaxX() && y < map.getMaxY()) {
                this.squareCount += this.countRectangle(x, y);
            }
        });

        return true;
    }

    @Override
    public String get() {
        return "" + squareCount;
    }

    protected int countRectangle(int x, int y) {
        int width = 1;
        int height = 1;
        int count = 0;

        while(x + width <= this.map.getMaxX() && y + height <= this.map.getMaxY()) {
            if(isRectangle(x, y, width, height)) {
                count++;
            }

            width++;
            height++;
        }

        return count;
    }

    protected boolean isRectangle(int x, int y, int width, int height) {
        return this.map.get(x, y) == '#' &&
                this.map.get(x + width, y) == '#' &&
                this.map.get(x, y + height) == '#' &&
                this.map.get(x + width, y + height) == '#';
    }

}

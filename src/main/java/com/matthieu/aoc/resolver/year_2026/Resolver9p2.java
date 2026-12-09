package com.matthieu.aoc.resolver.year_2026;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Direction;
import com.matthieu.aoc.model.Point;

public class Resolver9p2 extends Resolver9p1 {
    
    private Point cursor;
    private Direction direction;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        super.prepareData(values);
        this.cursor = new Point(0, 0);
        this.direction = Direction.EAST;
    }

    @Override
    public boolean solve() throws Exception {
        super.solve();



        return true;
    }

    private boolean hasClosedArea() {
        return this.board.cellStream()
            .filter(c -> c.value() == '.')
            .
    }

}

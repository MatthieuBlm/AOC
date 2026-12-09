package com.matthieu.aoc.resolver.year_2026;

import static com.matthieu.aoc.model.Direction.EAST;
import static com.matthieu.aoc.model.Direction.NORTH;
import static com.matthieu.aoc.model.Direction.SOUTH;
import static com.matthieu.aoc.model.Direction.WEST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Direction;
import com.matthieu.aoc.model.Point;
import com.matthieu.aoc.model.matrix.CharMatrix;
import com.matthieu.aoc.model.tuple.Duo;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver9p1 implements Resolver {

    protected static final List<Character> NORTH_CONNECTIONS = List.of('|', 'F', '7');
    protected static final List<Character> EAST_CONNECTIONS = List.of('-', 'J', '7');
    protected static final List<Character> SOUTH_CONNECTIONS = List.of('|', 'J', 'L');
    protected static final List<Character> WEST_CONNECTIONS = List.of('-', 'F', 'L');

    protected CharMatrix board;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.board = new CharMatrix(values);
    }

    @Override
    public boolean solve() throws Exception {
        final AtomicBoolean hasNewWire = new AtomicBoolean(false);
        
        do {
            hasNewWire.set(false);
            CharMatrix newBoard = new CharMatrix(board.getWidth(), board.getHeight(), board::get);

            this.board.forEach((x, y, c) -> {
                if(c != '.') return;

                List<Direction> available = this.getAvailableDirections(new Point(x, y));

                if(available.size() == 2) {
                    newBoard.set(x, y, this.getWireFromDirections(available));
                    hasNewWire.set(true);
                }
            });

            this.board = newBoard;

        } while(hasNewWire.get());
    
        return true;
    }

    @Override
    public String get() {
        System.out.println(board.toString());
        return this.getPrintTime() + "";
    }

    protected enum ConnectionType {
        AVAILBALE, BLOCKED, CONNECTED;
    }

    protected char getWireFromDirections(List<Direction> connections) {
        if(connections.size() != 2) {
            throw new IllegalStateException("Should have two connections to create wire");
        }

        if(connections.contains(NORTH) && connections.contains(EAST)) return 'L';
        if(connections.contains(NORTH) && connections.contains(SOUTH)) return '|';
        if(connections.contains(NORTH) && connections.contains(WEST)) return 'J';
        if(connections.contains(EAST) && connections.contains(SOUTH)) return 'F';
        if(connections.contains(EAST) && connections.contains(WEST)) return '-';
        if(connections.contains(SOUTH) && connections.contains(WEST)) return '7';

        throw new IllegalStateException("Should not be reached");
    }

    protected List<Direction> getAvailableDirections(Point p) {
        final List<Direction> connected = this.getConnectedDirections(p);

        // Enough wire to create new one
        if(connected.size() == 2) {
            return connected;
        }

        return Arrays.stream(Direction.values())
                    .map(d -> new Duo<>(d, p.add(d.getVector())))
                    .filter(duo -> board.isIn(duo.b()) && (board.get(duo.b()) == '.' || connected.contains(duo.a())))
                    .map(Duo::a)
                    .toList();
    }

    protected List<Direction> getConnectedDirections(Point p) {
        List<Direction> connections = new ArrayList<>();

        Point north = p.add(NORTH.getVector());
        Point east = p.add(EAST.getVector());
        Point south = p.add(SOUTH.getVector());
        Point west = p.add(WEST.getVector());

        if(board.isIn(north) && NORTH_CONNECTIONS.contains(board.get(north))) {
            connections.add(NORTH);
        }
        if(board.isIn(east) && EAST_CONNECTIONS.contains(board.get(east))) {
            connections.add(EAST);
        }
        if(board.isIn(south) && SOUTH_CONNECTIONS.contains(board.get(south))) {
            connections.add(SOUTH);
        }
        if(board.isIn(west) && WEST_CONNECTIONS.contains(board.get(west))) {
            connections.add(WEST);
        }
        
        return connections;
    }

    protected long getPrintTime() {
        final AtomicLong time = new AtomicLong();

        this.board.forEach((x, y, c) -> {
            if(c == '.' || c == '#') {
                return;
            }

            long currentTime = 0;

            if(c == '|') {
                currentTime = 2;
            } else if(c == '-') {
                currentTime = 3;
            } else if(c == 'F') {
                currentTime = 5;
            } else if(c == '7') {
                currentTime = 7;
            } else if(c == 'L') {
                currentTime = 11;
            } else if(c == 'J') {
                currentTime = 13;
            }

            long factor = 1 + y + 1000 * x;

            time.addAndGet(factor * currentTime);
        });

        return time.get();
    }

}

package com.matthieu.aoc.resolver.year_2026;

import java.util.ArrayList;
import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Point;
import com.matthieu.aoc.model.graph.DijkstraSolver;
import com.matthieu.aoc.model.graph.Node;
import com.matthieu.aoc.model.matrix.CharMatrix;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver10p1 implements Resolver {

    protected List<CharMatrix> maps;
    protected List<List<Region>> regions;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        List<String> regionLines = new ArrayList<>();

        this.maps = new ArrayList<>();
        this.regions = new ArrayList<>();

        while(values.size() != 0) {
            String line = values.remove(0);

            if(line.equals("")) {
                this.maps.add(new CharMatrix(regionLines));
                regionLines = new ArrayList<>();
            } else {
                regionLines.add(line);
            }
        }

        this.maps.add(new CharMatrix(regionLines));
    }

    @Override
    public boolean solve() throws Exception {
        
        for(CharMatrix map : maps) {
            this.regions.add(map.cellStream()
                    .filter(cell -> cell.value() == '@')
                    .map(cell -> new Point(cell.x(), cell.y()))
                    .map(robot -> buildRegion(robot, map))
                    .toList());
        }

        this.regions.stream().forEach(region -> {
            region.stream().forEach(r -> DijkstraSolver.calculateShortestPathFromSource(r.robot));
        });

        return true;
    }

    @Override
    public String get() {
        return "" + this.regions.stream()
                .mapToInt(region -> region.stream().mapToInt(r -> r.shelter.getDistance() - 1).sum())
                .mapToLong(distance -> (long) distance)
                .reduce((a, b) -> a * b)
                .getAsLong();
    }

    protected Region buildRegion(Point robotPosition, CharMatrix map) {
        Node robot = new Node("robot");

        Region region = new Region();

        region.robot = robot;
        region.robotPosition = robotPosition;
        region.map = map;

        addToPath(-1, -1, robot, robotPosition.x(), robotPosition.y(), region);
        
        return region;
    }
    
    protected void addToPath(int fromX, int fromY, Node fromNode, int x, int y, Region region) {
        Node newNode = new Node();

        fromNode.addDestination(newNode, 1);
        newNode.addDestination(fromNode, 1);

        if(region.map.get(x, y) == 'S') {
            region.shelterPosition = new Point(x, y);
            region.shelter = newNode;
        }
 
        region.map.forEachNeigthboursCross(x, y, (nx, ny, c) -> {
            if((c == '.' || c == 'S') && !(fromX == nx && fromY == ny)) {
                addToPath(x, y, newNode, nx, ny, region);
            }
        });
    }

    
    protected class Region {
        protected Point robotPosition;
        protected Point shelterPosition;
        protected Node robot;
        protected Node shelter;
        protected CharMatrix map;
    }
    
}

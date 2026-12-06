package com.matthieu.aoc.resolver.year_2026;

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.matthieu.aoc.model.Point;
import com.matthieu.aoc.model.graph.DijkstraSolver;
import com.matthieu.aoc.model.graph.Node;
import com.matthieu.aoc.model.matrix.CharMatrix;

public class Resolver6p2 extends Resolver6p1 {
    
    private Point coords2026;

    @Override
    public boolean solve() throws Exception {
        Point coords2026A = findPointCoordinates(2026);
        Point one = findPointCoordinates(1);
        Point two = findPointCoordinates(2);
        Point three = findPointCoordinates(3);

        final Point trueOne = new Point(47, 30);
        final Point trueTwo = new Point(29, 59);
        final Point trueThree = new Point(56, 35);
        final Point center = new Point(20, 20);

        outerloop:
        for(int j = 0; j < 2; j++) {
            for(int i = 0; i < 4; i++) {
                Point transformedOne = new Point(trueOne.x() - one.x(), trueOne.y() - one.y());
                Point transformedTwo = new Point(trueTwo.x() - two.x(), trueTwo.y() - two.y());
                Point transformedThree = new Point(trueThree.x() - three.x(), trueThree.y() - three.y());
                
                if(transformedOne.equals(transformedTwo) && transformedTwo.equals(transformedThree)) {
                    coords2026 = new Point(coords2026A.x() + transformedOne.x(), coords2026A.y() + transformedOne.y());
                    break outerloop;
                } else {
                    coords2026A = rotateAround(coords2026A, center);
                    one = rotateAround(one, center);
                    two = rotateAround(two, center);
                    three = rotateAround(three, center);
                }
            }

            // Flip points horizontally
            coords2026A = new Point(grid.getMaxX() - coords2026A.x(), coords2026A.y());
            one = new Point(grid.getMaxX() - one.x(), one.y());
            two = new Point(grid.getMaxX() - two.x(), two.y());
            three = new Point(grid.getMaxX() - three.x(), three.y());
        }

        return true;
    }

    @Override
    public String get() {
        return coords2026.x() + "," + coords2026.y();
    }

    private Point findPointCoordinates(int pointId) {
        Node n = this.lights.get(pointId);
        Collection<Node> nodes = this.lights.values();

        // Corner A
        DijkstraSolver.resetDistances(nodes);
        DijkstraSolver.calculateShortestPathFromSource(corners.get(0));
        int distanceFromA = n.getDistance();
        
        List<Point> pointsFromA = IntStream.range(0, distanceFromA + 1)
            .mapToObj(i -> new Point(i, distanceFromA - i))
            .filter(Predicate.not(grid::isOut))
            .toList();

        // Corner B
        DijkstraSolver.resetDistances(nodes);
        DijkstraSolver.calculateShortestPathFromSource(corners.get(1));
        int distanceFromB = n.getDistance();

        List<Point> pointsFromB = IntStream.range(0, distanceFromB + 1)
            .mapToObj(i -> new Point(i, distanceFromB - i))
            .filter(Predicate.not(grid::isOut))
            .toList();

        List<Point> pointsBfromA = pointsFromB.stream()
            .map(p -> new Point(grid.getMaxX() - p.x(), p.y()))
            .toList();

        printPoints(Stream.of(pointsFromA, pointsBfromA).flatMap(List::stream).toList());

        return pointsBfromA.stream().filter(p -> p.x() + p.y() == distanceFromA).findAny().orElseThrow();
    }

    private Point rotateAround(Point p, Point center) {
        return new Point(p.y() - center.y() + center.x(), -(p.x() - center.x()) + center.y());
    }

    private void printPoints(List<Point> points) {
        final CharMatrix m = new CharMatrix(grid.getWidth(), grid.getHeight(), () -> '.');

        points.stream().forEach(p -> m.set(p, '#'));

        System.out.println(m);
        System.out.println("");
    }
}

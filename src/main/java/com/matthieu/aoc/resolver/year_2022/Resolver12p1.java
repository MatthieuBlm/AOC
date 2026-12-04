package com.matthieu.aoc.resolver.year_2022;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.graph.DijkstraSolver;
import com.matthieu.aoc.model.graph.Node;
import com.matthieu.aoc.model.matrix.CharMatrix;
import com.matthieu.aoc.model.matrix.Matrix;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver12p1 implements Resolver {

	private CharMatrix map;
	private Matrix<Node> nodes;
	private Node start;
	private Node destination;
	
	@Override
	public void prepareData(List<String> values) throws PrepareDataException {
		this.map = new CharMatrix(values);
		this.nodes = new Matrix<>(map.getWidth(), map.getHeight(), () -> new Node());
		
		this.nodes.forEach((x, y, n) -> {
			char nodeElevation = this.map.get(x, y);
			
			this.map.forEachNeigthboursCross(x, y, (nx, ny, nc) -> {
				if(Math.abs(nodeElevation - nc) <= 1 || (nodeElevation == 'Z' && nc == 'E') || (nodeElevation == 'S' && nc == 'a')) {
					n.addDestination(this.nodes.get(nx, ny), 1);
				}
			});
		});
		
		this.start = this.map.cellStream().filter(cell -> cell.value() == 'S').map(cell -> nodes.get(cell.x(), cell.y())).findAny().orElseThrow();
		this.destination = this.map.cellStream().filter(cell -> cell.value() == 'E').map(cell -> nodes.get(cell.x(), cell.y())).findAny().orElseThrow();
		
	}
	
	@Override
	public boolean solve() throws Exception {
		DijkstraSolver.calculateShortestPathFromSource(start);
		return true;
	}

	@Override
	public String get() {
		return destination.getDistance() + "";
	}

}

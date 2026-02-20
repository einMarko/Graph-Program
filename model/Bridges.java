package model;

import java.util.ArrayList;

public class Bridges {

	private ArrayList<String> bridges = new ArrayList<String>();
	
	public Bridges(AdjacencyMatrix am) throws GraphException {
		calcBridges(am);
	}
	
	public ArrayList<String> getBridges() {
		return bridges;
	}
	
	public void calcBridges(AdjacencyMatrix am) throws GraphException {
		AdjacencyMatrix adjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
		AdjacencyMatrix tempAdjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
		int size = adjacencyMatrix.getMatrix().length;
		PathMatrix pathMatrix = new PathMatrix(adjacencyMatrix);
		Components components = new Components(pathMatrix);
		int componentCount = components.getComponentCount();
		
		for(int i = 0; i<size; i++) {
			for(int j = 0; j<size; j++) {
				if(adjacencyMatrix.getMatrix()[i][j] == 1) {
					tempAdjacencyMatrix.getMatrix()[i][j] = 0;
					PathMatrix tempPathMatrix = new PathMatrix(tempAdjacencyMatrix);
					Components tempComponents = new Components(tempPathMatrix);
					if(tempComponents.getComponentCount() > componentCount) {
						bridges.add("[" + Utils.getCharForNumber(j+1) + "," + Utils.getCharForNumber(i+1) + "]");
						bridges.add("[" + Utils.getCharForNumber(i+1) + "," + Utils.getCharForNumber(j+1) + "]");
					}
					tempAdjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
				}
			}
		}
	}
	
	public void printBridges() {
		for(int i = 0; i<bridges.size(); i++) {
			System.out.println(bridges.get(i));
		}
	}
	
}

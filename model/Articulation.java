package model;

import java.util.ArrayList;

public class Articulation {

	private ArrayList<String> articulations = new ArrayList<String>();
	
	public Articulation(AdjacencyMatrix am) throws GraphException {
		calcArticulations(am);
	}
	
	public ArrayList<String> getArticulations() {
		return articulations;
	}
	
	public void calcArticulations(AdjacencyMatrix am) throws GraphException {
		AdjacencyMatrix adjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
		AdjacencyMatrix tempAdjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
		int size = adjacencyMatrix.getMatrix().length;
		PathMatrix pathMatrix = new PathMatrix(adjacencyMatrix);
		Components components = new Components(pathMatrix);
		int componentCount = components.getComponentCount()+1;
		
		for(int i = 0; i<size; i++) {
			for(int j = 0; j<size; j++) {
				tempAdjacencyMatrix.getMatrix()[i][j] = 0;
				tempAdjacencyMatrix.getMatrix()[j][i] = 0;
			}
			
			PathMatrix tempPathMatrix = new PathMatrix(tempAdjacencyMatrix);
			Components tempComponents = new Components(tempPathMatrix);
			if(tempComponents.getComponentCount() > componentCount) {
				articulations.add(Utils.getCharForNumber(i+1));
			}
			tempAdjacencyMatrix = new AdjacencyMatrix(Utils.cloneMatrix(am.getMatrix()));
		}
	}
	
	public void printArticulations() {
		String returnArticulations = "{";
		for(int i = 0; i<articulations.size(); i++) {
			returnArticulations += articulations.get(i) + ",";
		}
		returnArticulations += "}";
		returnArticulations = returnArticulations.substring(0, returnArticulations.lastIndexOf(",")) + returnArticulations.substring(returnArticulations.lastIndexOf(",")+1);
		
		System.out.println(returnArticulations);
	}
	
}

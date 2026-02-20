package model;

public class PathMatrix extends Matrix {
	
	public PathMatrix(AdjacencyMatrix am) throws GraphException {
		setMatrix(calcPathMatrix(am));
	}
	
	public Integer[][] calcPathMatrix(AdjacencyMatrix am) throws GraphException {
		Integer[][] potencyMatrix = Utils.cloneMatrix(am.getMatrix());
		Integer[][] pathMatrix = Utils.cloneMatrix(am.getMatrix());
		int size = potencyMatrix.length;
		
		//Diagonal to 1
		for(int i = 0; i<size; i++) {
			for(int j = 0; j<size; j++) {
				if(i == j) 
					pathMatrix[i][j] = 1;
			}
		}
		
		for(int k=2; k<size; k++) {
			potencyMatrix = Utils.multiplyMatrix(potencyMatrix, am.getMatrix());
			
			for(int i=0; i<size; i++) {
				for(int j=0; j<size; j++) {
					if(potencyMatrix[i][j] > 0)
						pathMatrix[i][j] = 1;
				}
			}
		}
		return pathMatrix;
	}

}

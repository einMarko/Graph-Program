package model;

public class DistanceMatrix extends Matrix {
	
	public DistanceMatrix(AdjacencyMatrix adj) throws GraphException {
		if(adj != null)
			setMatrix(calculateDistances(adj));
		else
			throw new GraphException("AdjacencyMatrix is null!");
	}
	
	
	public Integer[][] calculateDistances(AdjacencyMatrix am) throws GraphException {
		Integer[][] potencyMatrix = Utils.cloneMatrix(am.getMatrix());
		Integer[][] distanceMatrix = Utils.cloneMatrix(potencyMatrix);
		int size = am.getMatrix().length;
		
		for(int i=0; i<size; i++) {
			for(int j=0; j<size; j++) {
				if(i != j) {
					if(am.getMatrix()[i][j] == 0)
						distanceMatrix[i][j] = null;
				} else {
					distanceMatrix[i][j] = 0;
				}
			}
		}
		
		for(int k=2; k<size; k++) {
			potencyMatrix = Utils.multiplyMatrix(potencyMatrix, am.getMatrix());
			
			for(int i=0; i<size; i++) {
				for(int j=0; j<size; j++) {
					if(potencyMatrix[i][j] != 0 && distanceMatrix[i][j] == null)
						distanceMatrix[i][j] = k;
				}
			}
			
			if(!Utils.hasNulls(distanceMatrix)) 
				break;
		}
		return distanceMatrix;
	}

}

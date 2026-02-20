package model;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Eccentricity {
	
	private HashMap<String, Integer> eccentricities = new HashMap<String, Integer>();
	
	public Eccentricity(DistanceMatrix dm) {
		calcEccentricities(dm);
	}
	
	public void calcEccentricities(DistanceMatrix dm) {
		if(!Utils.hasNulls(dm.getMatrix())) {
			Integer[][] distanceMatrix = Utils.cloneMatrix(dm.getMatrix());
			
			int eccentricity;
			int charCount = 1;
			
			for(int i = 0; i<distanceMatrix.length; i++) {
				eccentricity = 0;
				for(int j = 0; j<distanceMatrix.length; j++) {
					if(distanceMatrix[i][j] > eccentricity)
						eccentricity = distanceMatrix[i][j];
				}
				eccentricities.put(Utils.getCharForNumber(charCount), eccentricity);
				charCount++;
			}
		} else {
			eccentricities = null;
		}
	}
	
	public HashMap<String, Integer> getEccentricities() throws GraphException {
		if(eccentricities != null)
			return eccentricities;
		else
			throw new GraphException("Eccentricities are null");
	}
	
	public Integer getDiameter() throws GraphException {
		if(eccentricities != null)
			return Collections.max(eccentricities.values());
		else
			throw new GraphException("Eccentricities are null");
	}
	
	public Integer getRadius() throws GraphException {
		if(eccentricities != null)
			return Collections.min(eccentricities.values());
		else
			throw new GraphException("Eccentricities are null");
	}
	
	public String getCenter() throws GraphException {
		if(eccentricities != null) {
			String center = "Z(G) = {";
			
			for(Map.Entry<String, Integer> entry : eccentricities.entrySet()) {
				if(entry.getValue() == getRadius()) {
					center += entry.getKey() + ",";
				}
			}
			
			center += "}";
			center = center.substring(0, center.lastIndexOf(",")) + center.substring(center.lastIndexOf(",")+1);
			return center;
		} else {
			throw new GraphException("Eccentricities are null");
		}
	}
	
	public void printEccentricities() throws GraphException {
		printRadius();
		printDiameter();
		printCenter();
	}
	
	public void printRadius() throws GraphException {
		System.out.println("rad(G) = " + getRadius());
	}
	
	public void printDiameter() throws GraphException {
		System.out.println("dm(G) = " + getDiameter());
	}
	
	public void printCenter() throws GraphException {
		System.out.println(getCenter());
	}

}

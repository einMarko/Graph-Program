package model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Components {
	
	int componentCount = 0;
	private HashMap<String, Integer> components = new HashMap<String, Integer>();
	
	public Components(PathMatrix pm) throws GraphException {
		calcComponents(pm);
	}
	
	public HashMap<String, Integer> getComponents() {
		return components;
	}
	
	public int getComponentCount() {
		int componentCount = 0;
		for(int value : components.values()) {
			if(value > componentCount)
				componentCount++;
		}
		return componentCount;
	}
	
	public void calcComponents(PathMatrix pm) throws GraphException {
		Integer[][] pathMatrix = Utils.cloneMatrix(pm.getMatrix());
		int size = pm.getMatrix().length;
		Integer compCount = 0;
		
		for(int i = 0; i<size; i++) {
			for(int j = 0; j<size; j++) {
				if(pathMatrix[i][j] == 1) {
					Integer compLetter;
					
					if(!components.containsKey(Utils.getCharForNumber(i+1))) {
						if(!components.containsKey(Utils.getCharForNumber(j+1))) {
							compCount++;
							components.put(Utils.getCharForNumber(i+1), compCount);
							components.put(Utils.getCharForNumber(j+1), compCount);
						} else {
							compLetter = components.get(Utils.getCharForNumber(j+1));
							components.put(Utils.getCharForNumber(i+1), compLetter);
						}
					} else {
						if(!components.containsKey(Utils.getCharForNumber(j+1))) {
							compLetter = components.get(Utils.getCharForNumber(i+1));
							components.put(Utils.getCharForNumber(i+1), compLetter);
						}
					}
				}
			}
		}
	}
	
	public void printComponents() {
		int count = Collections.max(components.values());
		int currentValue = 1;
		String returnComponents = "c(G) = " + count;
		returnComponents += "\n (K(" + currentValue + "), {";
		
		for(Map.Entry<String, Integer> entry : components.entrySet()) {
			if(entry.getValue() == currentValue) {
				returnComponents += entry.getKey() + ",";
			} else {
				currentValue++;
				returnComponents += "}";
				returnComponents = returnComponents.substring(0, returnComponents.lastIndexOf(",")) + returnComponents.substring(returnComponents.lastIndexOf(",")+1);
				returnComponents += "\n (K(" + currentValue + "), {";
				returnComponents += entry.getKey() + ",";
			}
		}
		returnComponents += "}";
		returnComponents = returnComponents.substring(0, returnComponents.lastIndexOf(",")) + returnComponents.substring(returnComponents.lastIndexOf(",")+1);
		System.out.println(returnComponents);
	}

}

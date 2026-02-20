package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Blocks {
	
	///private ArrayList<String> nodes = new ArrayList<String>();
	private HashMap<Integer, ArrayList> blocks = new HashMap<Integer, ArrayList>();
	
	public Blocks(AdjacencyMatrix am) throws GraphException {
		calcBlocks(am);
	}
	
	public HashMap<Integer, ArrayList> getBlocks() {
		return blocks;
	}
	
	public void calcBlocks(AdjacencyMatrix am) throws GraphException {
		Integer[][] adjacencyMatrix = Utils.cloneMatrix(am.getMatrix());
		int size = adjacencyMatrix.length;
		ArrayList<String> tempNodes = new ArrayList<String>();
		int blockCount = 0;
		
		for(int i = 0; i<size; i++) {
			tempNodes.add(Utils.getCharForNumber(i+1));
			for(int j = 0; j<size; j++) {
				if(adjacencyMatrix[i][j] == 1) {
					tempNodes.add(Utils.getCharForNumber(j+1));
				}
			}
			
			System.out.println(tempNodes + ", " + tempNodes.size());
			
			if(tempNodes.size() == 2) {
				blockCount++;
				if(blockCount != 1) {
				for(Map.Entry<Integer, ArrayList> entry : blocks.entrySet()) {
					ArrayList<String> nodes = entry.getValue();
					if(nodes.contains(tempNodes.get(0))) {
						nodes.remove(tempNodes.get(0));
					}
					blocks.put(entry.getKey(), nodes);
				}
				blocks.put(blockCount, tempNodes);
				} else {
					blocks.put(blockCount, tempNodes);
				}
			} else {
				blockCount++;
				blocks.put(blockCount, tempNodes);
			}
			tempNodes.clear();
		}
	}
	
	public void printBlocks() {
		String returnBlocks = "{";
		int currentBlock = 1;
		for(Map.Entry<Integer, ArrayList> entry : blocks.entrySet()) {
			ArrayList<String> nodes = entry.getValue();
			for(int i=0; i<nodes.size(); i++) {
				returnBlocks += nodes.get(i) + ",";
				returnBlocks += "}";
				returnBlocks = returnBlocks.substring(0, returnBlocks.lastIndexOf(",")) + returnBlocks.substring(returnBlocks.lastIndexOf(",")+1);
			}
			returnBlocks += "{";
		}
		returnBlocks += "}";
		returnBlocks = returnBlocks.substring(0, returnBlocks.lastIndexOf(",")) + returnBlocks.substring(returnBlocks.lastIndexOf(",")+1);
	}
}

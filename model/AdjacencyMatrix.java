package model;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class AdjacencyMatrix extends Matrix {
	
	public AdjacencyMatrix(String fileName) throws GraphException {
		setMatrix(matrixFromCsv(fileName));
	}

	public AdjacencyMatrix(Integer[][] adjacencyMatrix) {
		setMatrix(adjacencyMatrix);
	}

	public Integer[][] matrixFromCsv(String filename) throws GraphException {
		Path filePath = Paths.get(filename);
		String seperator = ";";
		Integer adjacencies[][];
    	if (filename != null) {
    		try (BufferedReader br = Files.newBufferedReader(filePath)) {
    			int linesCount = 0;
    			ArrayList<String[]> lines = new ArrayList<>();
    			
    			String line;
    			while((line=br.readLine()) != null) {
    				String[] currentLine = line.split(seperator);
    				lines.add(currentLine);
    				linesCount++;
    			}
    			
    			adjacencies = new Integer[linesCount][linesCount];
    			
    			for(int i=0; i<lines.size(); i++) {
    				for(int j=0; j<lines.get(i).length; j++) {
    					try {
    						adjacencies[i][j] = Integer.parseInt(lines.get(i)[j]);
    					} catch(NumberFormatException e) {
    						throw new GraphException("All values have to be integers!");
    					}
    				}
    			}
    			
    			return adjacencies;
    			
    		} catch (FileNotFoundException e) {
    			throw new GraphException("File could not be found!");
			} catch (IOException e) {
				throw new GraphException("IO-Error: " + e.getMessage());
			}
    	} else {
    		throw new GraphException("Filename can not be null");
    	}
    }
}

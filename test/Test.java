package test;

import model.AdjacencyMatrix;
import model.Articulation;
import model.Blocks;
import model.Bridges;
import model.Components;
import model.DistanceMatrix;
import model.Eccentricity;
import model.GraphException;
import model.PathMatrix;

public class Test {
	
	public static void main(String[] args) throws GraphException {
		AdjacencyMatrix am = new AdjacencyMatrix("D:\\Developing\\Java\\GraphenProgramm\\test.csv");
		DistanceMatrix dm = new DistanceMatrix(am);
		Eccentricity ec = new Eccentricity(dm);
		PathMatrix pm = new PathMatrix(am);
		Components c = new Components(pm);
		Bridges bridges = new Bridges(am);
		Articulation a = new Articulation(am);
		
		//Blöcke noch nicht funktionstüchtig
		//Blocks b = new Blocks(am);
		
		System.out.println();
		System.out.println("=== Adjacency Matrix ===");
		am.printMatrix();
		
		System.out.println();
		System.out.println("=== Distance Matrix ===");
		dm.printMatrix();
		
		System.out.println();
		System.out.println("=== Eccentricities ===");
//		ec.printEccentricities();
		
		System.out.println();
		System.out.println("=== Path Matrix ===");
		pm.printMatrix();
		
		System.out.println();
		System.out.println("=== Components ===");
		c.printComponents();
		
		System.out.println();
		System.out.println("=== Articulations ===");
		a.printArticulations();
		
		System.out.println();
		System.out.println("=== Bridges ===");
		bridges.printBridges();
		
//		System.out.println();
//		System.out.println("=== Blocks ===");
//		//b.printBlocks();
//		System.out.println(b.getBlocks());
	}

}

package model;

import java.util.Arrays;

public class Matrix {
	
	private Integer[][] matrix;
	
	public Integer[][] getMatrix() {
		return this.matrix;
	}
	
	public void setMatrix(Integer[][] matrix) {
		this.matrix = matrix;
	}
	
	public void printMatrix() {
		String str = "";
		for(Integer[] i : this.matrix) {
			str += Arrays.toString(i) + "\n";
		}
		System.out.println(str);
	}

}

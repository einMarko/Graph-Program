package model;

import java.util.Arrays;

public class Utils {
	
	public static Integer[][] multiplyMatrix(Integer[][] m1, Integer[][] m2) throws GraphException {
		if(m1.length == m2.length && m1.length > 0) {
			int size = m1.length;
			Integer[][] m3 = new Integer[size][size];
			
			for(int i=0; i<size; i++) {
				for(int j=0; j<size; j++) {
					m3[i][j] = 0;
					for(int k=0; k<size; k++) {
						m3[i][j] += m1[i][k] * m2[k][j];
					}
				}
			}
			return m3;
		} else {
			throw new GraphException("Both Matrixes have to be the same size!");
		}
	}
	
	public static boolean hasNulls(Integer[][] matrix) {
		for(Integer[] i : matrix) {
			if (Arrays.asList(i).contains(null)) {
				return true;
			}
		}
		return false;
	}
	
	public static Integer[][] cloneMatrix(Integer[][] matrix) {
		int size = matrix.length;
        Integer[][] duplicatedMatrix = new Integer[size][size];

        for (int i=0; i<size; i++) {
            System.arraycopy(matrix[i], 0, duplicatedMatrix[i], 0, size);
        }

        return duplicatedMatrix;
    }
	
	//Converts an int to an ASCII-Character, starting with 65 (A)
	public static String getCharForNumber(int i) {
	    return i > 0 && i < 27 ? String.valueOf((char)(i + 64)) : null;
	}

}

package rotatingCube;

public class Matrix3D {

	//Rotates around the Z axis using keys a and d.
	public static double[] rotateZ(double[] v, double angle) {
		double cos = Math.cos(angle);
		double sin = Math.sin(angle);
	
		return new double[] {
				v[0] * cos - v[1] * sin,
				v[0] * sin + v[1] * cos,
				v[2]
		};
	}
	//Rotates around the x-axis using w and s.
	public static double[] rotateX(double[] v, double angle) {
		double cos = Math.cos(angle);
		double sin = Math.sin(angle);
		return new double[] {
				v[0],
				v[1] * cos - v[2] * sin,
				v[1] * sin + v[2] * cos
		};
	}
	//Rotates around the y-axis using q and e.
	public static double[] rotateY(double[] v, double angle) {
		double cos = Math.cos(angle);
		double sin = Math.sin(angle);
		return new double[] {
				v[0] * cos + v[2] * sin,
				v[1],
				v[0] * sin * -1 + v[2] * cos
		};
	}
	
	//Apply's any rotations made given the new angle(s) by looping through all vertices,
	// setting an array of doubles = to each vertex [i] then performing the x,y,z rotations,
	// one after another, this means the x rotation is applied first, then the y based of the x rotated cords,
	// then the z off of y.
	// returns a 2D array of doubles - the vertices with rotations applied.
	public static double[][] applyRotation(double[][] vertices,
											double angleX,
									        double angleY,
									        double angleZ) {
		
		double[][] result = new double[8][3];
		
		for (int i = 0; i < vertices.length; i++) {
			
			double[] v = vertices[i];
			v = rotateX(v, angleX);
			v = rotateY(v, angleY);
			v = rotateZ(v, angleZ);
			result[i] = v;
			
		}
		return result;
	}
}

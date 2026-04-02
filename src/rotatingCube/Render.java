package rotatingCube;

import java.awt.Graphics;

public class Render {

	private int width, scale;
	
	public Render(int width, int height, int scale) {
		
		this.width = width;
		this.scale = scale;
	}
	
	//Takes x y values of vertices, drops the z cord, scales them and centers them. 
	// Returns position visualized on JFrame.
	public int[] project(double[] vertex) {
		int screenX = (int) (vertex[0] * scale + width/2);
		int screenY = (int) (vertex[1] * scale + width/2);
		return new int[] {screenX, screenY};
	}
	
	//Receives newly rotated vertices and finds on screen values with project() then paints lines given x1, y1, x2, y2 cords.
	public void draw(Graphics g, double[][] vertices, int[][] edges) {
		
		int[][] projected = new int[8][2];
		
		for (int i = 0; i < vertices.length; i++) {
			projected[i] = project(vertices[i]);
		}
		
		for (int[] edge : edges) {
			int[] a = projected[edge[0]];
			int[] b = projected[edge[1]];
			g.drawLine(a[0], a[1], b[0], b[1]);
		}
	}
}

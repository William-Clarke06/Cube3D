package rotatingCube;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Main extends JPanel{

	private Cube3D cube = new Cube3D();
	private Render renderer = new Render(800, 800, 150);
	private double angleX = 0;
	private double angleY = 0; 
	private double angleZ = 0;
	private static final double step = Math.toRadians(3);
	
	
	//Applys all rotations made and renders new graphics
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		double[][] rotated = Matrix3D.applyRotation(cube.vertices, angleX, angleY, angleZ);
		
		
			
		g.setColor(Color.WHITE);
		renderer.draw(g, rotated, cube.edges);
		
		g.setColor(Color.GREEN);
		
		//Rx matrix:
		g.drawString("Rx (" + Math.round(Math.toDegrees(angleX)) +"°):", 10, 20);
		g.drawString(String.format("| 1.00   0.00   0.00 |"), 10, 40);
		g.drawString(String.format("| 0.00  %5.2f  %5.2f |", Math.cos(angleX), -Math.sin(angleX)), 10, 60);
		g.drawString(String.format("| 0.00  %5.2f  %5.2f |", Math.sin(angleX), Math.cos(angleX)), 10, 80);
		
		
		//Ry matrix:
		g.drawString("Ry (" + Math.round(Math.toDegrees(angleY)) +"°):", 10, 120);
		g.drawString(String.format("| %5.2f  0.00  %5.2f |", Math.cos(angleY), Math.sin(angleY)),  10, 140);
		g.drawString(String.format("| 0.00   1.00   0.00 |"), 10, 160);
		g.drawString(String.format("| %5.2f  0.00  %5.2f |", -Math.sin(angleY), Math.cos(angleY)), 10, 180);
		
		//Rz matrix:
		g.drawString("Rz (" + Math.round(Math.toDegrees(angleZ)) + "°):", 10, 220);
		g.drawString(String.format("| %5.2f  %5.2f  0.00 |", Math.cos(angleZ), -Math.sin(angleZ)), 10, 240);
		g.drawString(String.format("| %5.2f  %5.2f  0.00 |", Math.sin(angleZ), Math.cos(angleZ)), 10, 260);
		g.drawString(String.format("| 0.00   0.00   1.00 |"), 10, 280);
		
		
		//Vetex positions -scale
		g.drawString("Vertices position reletive to (0,0):", 600, 20);
		for(int i = 0; i < rotated.length; i++) {
			g.drawString(String.format("v%d: (%5.2f, %5.2f, %5.2f)", 
										i, rotated[i][0], rotated[i][1], rotated[i][2]),
										640, 40 + (i * 20));
		}
		
		g.drawString("Application controls:", 10, 680);
		g.drawString("W/S: rotate around x-axis", 10, 700);
		g.drawString("Q/E: rotate around y-axis", 10, 720);
		g.drawString("A/D: rotate around z-axis", 10, 740);
	}
	
	public static void main(String[] args) {
		
		//Calculations to center JFrame.
		Dimension ss = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
		int x = ss.width/2 - 400;
		int y = ss.height/2 - 400;
		
		//Creates JFrame and centers it on screen.
		JFrame frame = new JFrame("Rotating Cube");
        frame.setBounds(x, y, 800, 800);
        frame.getContentPane().setBackground(Color.BLACK);
        //Ends program when window is closed.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Creates JPanel where paintComponent draws.
        Main panel = new Main();
        panel.setBackground(Color.BLACK);
        panel.setOpaque(true);

        frame.add(panel);
        frame.setVisible(true);
        
        
        //lets us override keyPressed
        frame.addKeyListener(new KeyAdapter() {
        	
        	//a d rotate around z, w s rotate around x, q e rotate around y.
        	@Override
        	public void keyPressed(KeyEvent e) {
        		if (e.getKeyCode() == KeyEvent.VK_A) {
        			panel.angleZ -= step;
        		}
        		if (e.getKeyCode() == KeyEvent.VK_D) {
        			panel.angleZ += step;
        		}
        		if (e.getKeyCode() == KeyEvent.VK_W) {
        			panel.angleX -= step;
        		}
        		if (e.getKeyCode() == KeyEvent.VK_S) {
        			panel.angleX += step;
        		}
        		if (e.getKeyCode() == KeyEvent.VK_Q) {
        			panel.angleY += step;
        		}
        		if (e.getKeyCode() == KeyEvent.VK_E) {
        			panel.angleY -= step;
        		}
        		//All key inputs will force a repaint.
        		panel.repaint();
        	}
        });
        //Ensures keyboard inputs are seen.
        frame.setFocusable(true);
        frame.requestFocus();
	}

}

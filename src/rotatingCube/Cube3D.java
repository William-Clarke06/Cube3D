package rotatingCube;

import java.awt.*;
import javax.swing.*;

public class Cube3D  {
	
	//Defines the  8 vertices (corners of a cube on a cartesian plane centered at (0,0).
	double[][] vertices = {
			{-1, -1, -1}, //0
			{1, -1, -1},  //1
			{1, 1, -1},   //2
			{-1, 1, -1},  //3
			{-1, -1, 1},  //4
			{1, -1, 1},   //5
			{1, 1, 1},    //6
			{-1, 1, 1}    //7
	};
	
	//Stores what vertices are connected to form the cube so edges can be drawn as lines.
	int[][] edges = {
			{0, 1}, {1, 2}, {2, 3}, {0, 3}, //Back face
			{4, 5}, {5, 6}, {6, 7}, {7, 4}, //Front face
			{0, 4}, {1, 5}, {3, 7}, {2, 6}  //Sides
	};
}

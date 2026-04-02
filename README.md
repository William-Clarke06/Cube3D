Rotating 3D Cube - Linear Algebra Project

This Java program renders a 3D cube frame and allows it to be rotated around the x, y and z axis
using the keyboard. I built this from scratch with java.swing and no 3D graphics libraries. All
rotation is done using rotation matrices derived from linear algebra lectures.

---

# The Maths

The idea is that the rotation of coordinates in a 3D space is done by linear transformation.
It can be represented as matrix multiplication. Each corner of the cube is a vector in R3 and
rotating that point is done by multiplying it by the given rotation matrix.

# The cube

The cube is centered at the origin (0,0) and has 8 vertices:
			{-1, -1, -1}, //0
			{1, -1, -1},  //1
			{1, 1, -1},   //2
			{-1, 1, -1},  //3
			{-1, -1, 1},  //4
			{1, -1, 1},   //5
			{1, 1, 1},    //6
			{-1, 1, 1}    //7
			
These are all stored in a 2D array "vertices" with each entry being a double to allow for rotation.
Each row is a vertex and each column is a axis or dimension (x, y, z).

# Rotation Matrices
Rotation matrices are used to move a point around a certain axis given an angle. Whichever axis
you are rotating about that coordinate is left unchanged so the vertexs' cords are multiplied by 1.
The other two coordinates are multiplied by +-sin or +-cos and summed to find the new position.

---
Given angle A:
To rotate a vector (x, y, z) around the x-axis - x remains unchanged:

Rx(A) = | 1    0       0      |     
        | 0   cos(A)  -sin(A) |    
        | 0   sin(A)   cos(A) |     
        
which gives:
x' = x
y' = y·cos(A) - z·sin(A)
z' = y·sin(A) + z·cos(A)

---

To rotate a vector (x, y, z) around the y-axis - y remains unchanged:

Ry(A) = | cosA    0    sinA  |     
        | 0       1      0   | 
        |-sin(A)  0   cos(A) |   
        
which gives:
x' =  x·cos(A) + z·sin(A)
y' = y
z' = x·-sin(A) + z·cos(A)

---

To rotate a vector (x, y, z) around the z-axis - z remains unchanged:

Rz(A) = | cos(A)  -sin(A)   0 |
        | sin(A)   cos(A)   0 |
        |   0        0      1 |
        
which gives:
x' = x·cos(A) - y·sin(A)
y' = x·sin(A) + y·cos(A)
z' = z

------

Why it works?
A point on a circle with radius 1 has a position (cosA, sinA) at angle A.  When rotated each point
is moves in a circle around that axis.  The program works by taking the user input (q,w,e,a,s,d) which 
increment or decrement the x angle, y angle or z angle by 3 degrees or 0.05236 radians.  The each time
the angle is changed a new position is calculated for each of the 8 vertex. If the angle = 0, then
nothing changes, if the angle = 90 degrees then sine = 1 and cos = 0 so the values would swap around.

---

Applying multiple rotations:
When rotating around an axis you are doing a transformation on all of the verteces one at a time.
For example, {-1, 1, -1} etc would be multiplied by the given rotation matrix, resulting in a vector
in R^3. When rotating around 3 axis you are just doing 3 transformations one after the other.
It is important to note that the order of applying the transformation onto the point vector matters.
The order should be Rz(Ry(Rx(v))) starting with Rx then applying the others on that result.  We
see this in lecture 8 of linear algebra.  This is the same as multiplying the matrices then 
applying them to the vector but for simplicity in the code we just do one transformation at a time.
The order matters because matrix multiplication is not commutative. This function uses the original
vertex entries each time it is called since the x,y and z angle never resets.

---

Projection:
Once the vertices have been rotated as 3D points we have to draw them on the 2D screen.  This
is done by projecting from R^3 --> R^2.  In the rotation functions we simply take the 3 vector
entries x, y and z and multiply and sum them by the entries of the rotation matrix. Here we are
doing something similar but essentially multiply the z (3rd dimension) entry by 0 or basically
we dont include it in the maths of the project function or the render function that draws the box.
In the project function we also scale each point by 150 (changes how large the cube is) and then
center it in the screen for visuals.
This is a projection from R^3 --> R^2. As we know from lecture 7 this is a linear transformation
and the standard matrix (Mt) for the projection would look like this:

Mt = | 1  0  0 |
	 | 0  1  0 |
	 | 0  0  0 |
	 
	 (to scale it each 1 would be multiplied by 150 and after half the width of the application
	  is added to the resulting x and y values with z being discarded.)
	  
this transformation results in the vector v = |x| which can then be used to draw a line between
											  |y|
these points to fully draw and visualize the boxes edges.
 
 
------

Program flow:
Program is started, angle x, y or z is changed by user, this calls the paint function which
calls the apply rotation function with the inputs of the original cube points (unchanged) and 
the x, y and z angles regardless if they have been changed or not. The apply rotation function 
loads all information and calls each rotation function given a vector and the angle. 
Each rotate function then applys the linear transformation by taking each vector entry and
multiplying and summing it by the values of the rotation matrix for that axis.  The first one 
is returned then the next applys and the same thing happens until all 3 rotation matricies have 
been applied regardless if it was rotated on that axis.  This loops until all 8 vectors have been
rotated and result is added to a 2 dimensional array of doubles which is returned.

Once returned the render classes draw function is called, given the rotated vertex values and 
the edge connections. This function loops through the rotated vertices calling project function
and adding them to a 2D array "projected". The project function applys the projection mathematics
by scaling x and y and adding half the width of the screen to return a pixel value x and y on the screen.
The z coordinate is dropped by not being included in the returned interger array.

Then for each edge in the edges array, a line is drawn between each point using their freshly
calculated x and y values. This is what we see on the application window when we rotated the cube
on any axis.

The current rotation angle and matrix of each axis is displayed in the top left corner using 
the mathematics already calculated and the position of all 8 points on the cube are displayed
in the top right hand corner.


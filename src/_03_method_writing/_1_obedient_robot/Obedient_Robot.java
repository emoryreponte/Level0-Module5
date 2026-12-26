package _03_method_writing._1_obedient_robot;

import java.awt.Color;

import org.jointheleague.graphical.robot.Robot;
import javax.swing.JOptionPane;

public class Obedient_Robot {
	
	public static void drawTriangle(Robot rob, int size, int x, int y)
	{
		rob.penDown();
		rob.setX(x);
		rob.setY(y);
		for (int i = 0; i < 3; i++)
		{
			rob.move(size);
			rob.turn(120);
		}
		rob.penUp();
	}
	
	public static void drawSquare(Robot rob, int size, int x, int y)
	{
		rob.penDown();
		rob.setX(x);
		rob.setY(y);
		for (int i = 0; i < 4; i++)
		{
			rob.move(size);
			rob.turn(90);
		}
		rob.penUp();
	}
	
	public static void drawPolygon(Robot rob, int size, int sides, int r, int g, int b, int x, int y)
	{
		rob.setPenColor(r,g,b);
		rob.penDown();
		rob.setX(x);
		rob.setY(y);
		int turnAmount = 360/sides;
		for (int i = 0; i < sides; i++)
		{
			rob.move(size);
			rob.turn(turnAmount);
		}
		rob.penUp();
	}
	
	public static void askPlayer(Robot rob)
	{
		String x = JOptionPane.showInputDialog(null, "where on the x axis would you like your shape");
		int X = Integer.parseInt(x);
		String y = JOptionPane.showInputDialog(null, "where on the y axis would you like your shape");
		int Y = Integer.parseInt(y);
		String r = JOptionPane.showInputDialog(null, "How intense do you want Red");
		int R = Integer.parseInt(r);
		String g = JOptionPane.showInputDialog(null, "How intense do you want Green");
		int G = Integer.parseInt(g);
		String b = JOptionPane.showInputDialog(null, "How intense do you want Blue");
		int B = Integer.parseInt(b);
		String sides = JOptionPane.showInputDialog(null, "How many sides do you want your polygon to have");
		int Sides = Integer.parseInt(sides);
		String size = JOptionPane.showInputDialog(null, "How large would you like each side to be");
		int Size = Integer.parseInt(size);
		
		drawPolygon(rob, Size, Sides, R, G, B, X, Y);
		
	}
	
	public static void main (String[] args)
	{
		Robot rob = new Robot();
		rob.setSpeed(100);
		//drawSquare(rob, 150, 300, 300);
		//drawTriangle(rob, 150, 100, 300);
		for (int i = 0; i >= -1; i++)
		{
			askPlayer(rob);
		}
		
	}
	
}

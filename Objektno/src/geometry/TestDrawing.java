package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class TestDrawing extends JPanel {

	public static void main(String[] args) {
		TestDrawing panel = new TestDrawing();
		JFrame frame = new JFrame();
		frame.setSize(800, 600);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(panel);
		frame.setVisible(true);
		
	}
	
	public void paint(Graphics g) {
//		g.setColor(Color.blue);
//		
//		
//		Point p = new Point(300,300);
//		p.draw(g);
//		Point p2 = new Point(450,450);
//		Line l1 = new Line(p, p2);
//		g.setColor(Color.red);
//		l1.draw(g);
//		
//		Rectangle r1 = new Rectangle(p, 50, 50);
//		g.setColor(Color.green);
//		r1.draw(g);
//		
////		Rectangle r2 = new Rectangle(p, -50, -50);
////		g.setColor(Color.orange);
////		r2.draw(g);
//		
//		Rectangle r2 = new Rectangle(new Point(100,100), 100, 100);
//		Circle c1 = new Circle(new Point(150,150), 50);
//		g.setColor(Color.orange);
//		r2.draw(g);
//		c1.draw(g);
//		
//		g.setColor(Color.MAGENTA);
//		c1.moveBy(200, 0);
//		c1.draw(g);
//		
//		g.setColor(Color.CYAN);
//		c1.moveTo(500, 300);
//		c1.draw(g);
		
	/*	Rectangle kvadrat = new Rectangle(new Point(200,200), 100, 100);
		kvadrat.draw(g);
		Circle krug = new Circle();
		int radius = (int) ((kvadrat.getWidth()*Math.sqrt(2))/2);
		Point center = new Point(kvadrat.getUpperLeft().getX() + kvadrat.getWidth()/2,
				kvadrat.getUpperLeft().getY() + kvadrat.getWidth()/2);
		krug.setCenter(center);
		krug.setRadius(radius);
		krug.draw(g);
	*/
		ArrayList<Shape> shapes = new ArrayList<Shape>();
		shapes.add(new Point(100,100));
		shapes.add(new Line(new Point(150,150), new Point(250,250)));
		shapes.add(new Rectangle(new Point(300,300), 100, 100));
		shapes.add(new Circle(new Point(450,300), 50));
		shapes.add(new Donut(new Point(350,250), 50, 30));
		
		for(Shape s : shapes) {
//			if(s instanceof Circle) {
//				s.draw(g);
//			}
			if(s instanceof Circle || s instanceof Rectangle) {
				s.draw(g);
			}
		}
		
	}

}

package test;


import shape.HorizontalLine;
import shape.Parallelogram;
import shape.Plane2D;
import shape.Point;
import shape.Rectangle;
import shape.Shape;
import shape.VerticalLine;

public class ShapeTest02 {
	public static void main(String[] args) {
		// 문제) 다형성을 구현하여 4가지 도형을 출력하시오
		// 인스턴스 배열 1번
			Shape[] shapes = new Shape[4];
			shapes[0] = new Point(); 
			shapes[1] = new HorizontalLine(12);
			shapes[2] = new VerticalLine(7);
			shapes[3] = new Rectangle(9, 5);
			shapes[4] = new Parallelogram(9, 5);
			
		// 인스턴스 배열 2번
			
		// 출력 1번
		
			for (int i=0; i<shapes.length; i++) {
//				shapes[i].draw();
//				System.out.println(shapes[i].toString());
				shapes[i].print();
				if(shapes[i] instanceof Plane2D) {
					System.out.println("Area: " + ((Rectangle)shapes[i]).getArea());
				}
				System.out.println();
			}
		
		// 출력 2번
			/*
			for(Shape s : shapes) {
				s.print();
				System.out.println();
			}
			*/
	}
}


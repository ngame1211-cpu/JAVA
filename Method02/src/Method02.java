import java.util.Scanner;

public class Method02 {
	
	// getArea()
	static double getArea(double radius, double pi) {
		double area = pi * radius * radius;
		return area;
	}
	static double getPerimeter(double radius, double pi) {
		double perimeter = 2 * pi * radius;
		return perimeter;
	}
	// getPerimeter
	
	public static void main(String[] args) {
		// 문제) 원의 반지름(실수)과 원주율(실수)을 입력하여 원의 면적과 원의 둘레를 구하시오.
		// 메서드명: getArea(), getPerimeter()
		Scanner sc = new Scanner(System.in);
		System.out.print("반지름 입력: ");
		double radius = sc.nextDouble();
		System.out.print("원주율 입력: ");
		double pi = sc.nextDouble();
			
		double area = getArea(radius, pi);
		double perimeter = getPerimeter(radius, pi);
		
		System.out.printf("면적: %.4f\n둘레: %.4f\n", area, perimeter);
		
		sc.close();
	}
}

import java.util.Scanner;

public class Method04 {
	static int calcMax(int a, int b, int c) {
		int max = a;
		if(b > max) {
			max = b;
		}
		if(c > max) {
			max = c;
		}
		return max;
	}
	
	static int calcMin(int a, int b, int c) {
		int min = a;
		if(b < min) {
			min = b;
		}
		if(c < min) {
			min = c;
		}
		return min;
	}
	
	public static void main(String[] args) {
		// 문제) 정수 a, b, c 3개를 입력하여 최대값과 최소값을 구하는 프로그램을 작성하시오.
		// 메서드명) calcMax(), calcMin()
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수a 입력: ");
		int a = sc.nextInt();
		
		System.out.print("정수b 입력: ");
		int b = sc.nextInt();
		
		System.out.print("정수c 입력: ");
		int c = sc.nextInt();
		
		// 메서드 호출
		int max = calcMax(a, b, c);
		int min = calcMin(a, b, c);
		
		System.out.printf("최대값: %d\n최소값: %d\n", max, min);
		sc.close();
	}
}

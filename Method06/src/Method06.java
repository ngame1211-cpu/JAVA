import java.util.Scanner;

public class Method06 {
	
	// 메서드 생성 - 문자를 출력
	static void putChar(int x, char c) {
		for(int i=1; i<=x; i++) {
			System.out.print(c + " ");
		}
	}
	
	public static void main(String[] args) {
		// 문제) 밑변(높이)과 출력할 문자를 입력하여, 좌하변이 직각인 직삼각형을 출력하시오.
		// putChar()
		Scanner sc = new Scanner(System.in);
		
		System.out.print("밑변(높이) 입력: ");
		int n = sc.nextInt();
		
		System.out.print("출력할 문자 입력: ");
		// String s = sc.next();
		char c = sc.next().charAt(0);
		
		for(int i=1; i<=n; i++) {
			// 메서드 호출
			putChar(i, c);
			System.out.println();
		}
		
		
		
		sc.close();
	}
}

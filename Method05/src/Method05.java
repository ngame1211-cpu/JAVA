import java.util.Scanner;

public class Method05 {
	
	// 열 제어 -> 출력
	static void putStar(int x) {
		for(int i=1; i<=x; i++) {
			System.out.print(i);
		}
	}
	
	public static void main(String[] args) {
		// 좌하변이 직각인 지감 삼각형을 메서드로 사용하여 자겅하시오
		// putStar()
		Scanner sc = new Scanner(System.in);
		
		System.out.print("밑변(높이) 입력: ");
		int n =sc.nextInt();
		
		// 행 제어;
		for(int i=1; i<=5; i++) {
			// 메서드 호철
			putStar(i);
			for(int j=1; j<=0; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		sc.close();
	}
}

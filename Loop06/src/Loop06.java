import java.util.Scanner;

public class Loop06 {
	public static void main(String[] args) {
		// 문제 밑변(높이)를 입력하여 직감 삼각형을 출력하고, 면적을 구하시오.
		// 조건문 없음.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("직각 삼각형을 출력합니다.");
		System.out.print("밑변(높이)입력: ");
		int n = sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			for (int j=1; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
		sc.close();
	}
}

import java.util.Scanner;

public class Method07 {
	static Scanner sc = new Scanner(System.in);
	
	// 배열을 생성하는 메서드
	static int[] makeArray(int[] a) {
		System.out.print("배열의 개수 입력: ");
		int n = sc.nextInt();
		
		a = new int[n];
		
		return a;
	}
	
	// 베열을 입력하는 메서드
	static void inputArray(int[] a) {
		for(int i=0; i<a.length; i++) {
			System.out.printf("%2d번 값 입력: ", i+1);
			a[i] = sc.nextInt();
		}
	}
	
	// 배열을 출력하는 메서드
	static void printArray(int[] a) {
		for(int i=0; i<a.length; i++) {
			System.out.printf("[%2d] = %2d\n", i, a[i]);
		}
	}
	
	public static void main(String[] args) {
		// 문제) 배열의 개수를 입력하여 배열을 생성하는 부분, 배열의 값을 입력하는 부분, 배열의 값을 출력하는 부분을 
		// 각각 메서드로 만들어 처리하는 프로그램을 작성하시오.
		int[] a = null;
		
		// 메서드 호출
		a = makeArray(a);
		
		inputArray(a);
		
		printArray(a);
		
		
		
	}
}

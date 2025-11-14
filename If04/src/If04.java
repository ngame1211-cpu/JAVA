import java.util.Scanner;

public class If04 {
	public static void main(String[] args) {
		// 문제) 국어, 영어, 수학 점수를 입력하여 총점, 평균 학점을 출력하시오.
		// 평균을 계산할 때는 명시적인 캐스팅을 사용하시오
		// 평균 소수점 첫째 자리까지 반올림하여 출력하시오.
		// int: kor, eng, mat, tot(정수), double: avg평균(실수), char: grd(문자)
		Scanner sc = new Scanner(System.in);
		
		System.out.print("국어 점수를 입력하시오.");
		int kor = sc.nextInt();
		
		System.out.print("영어 점수를 입력하시오.");
		int eng = sc.nextInt();
		
		System.out.print("수학 점수를 입력하시오.");
		int mat = sc.nextInt();
		
		int tot = kor + eng + mat;
		double avg = (double)tot / 3;
		char grd;
		
		if(avg >= 90) {
			grd = 'A';
		} else if(avg >= 80) {
			grd = 'B';
		} else if(avg >= 70) {
			grd = 'C';
		} else if(avg >= 60) {
			grd = 'D';
		} else {
			grd = 'F';
		}
		
		System.out.printf("총점: %d\n평균: %.1f\n학점: %c\n", tot, avg, grd);
		
		sc.close();
	}
}

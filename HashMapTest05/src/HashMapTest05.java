import java.util.HashMap;
import java.util.Scanner;

/*
문제)
1. 키는 한글단어, 값은 키에 대한 영어 단어를 저장하는 HashMap인 map을 생성하시오
2. 맵에 동물 단어 10개를 저장하시오.
3. 키보드로 동물 단어를 한글로 입력하면, 영어로 알려주는 사전 프로그램을 작성하시오.
4. 그만할 때까지 계속 반복되도록 프로그래밍하시오.

*/

public class HashMapTest05 {
	private static String input;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// 1. 해시맵 생성 - key: 한글 단어, value: 영어 단어
		HashMap<String, String> dict = new HashMap<String, String>();
		
	    // 2. 데이터 추가
		String[] korWord = {"고양이", "개구리", "물소", "코끼리", "원숭이", "토끼", "호랑이", "사자", "낙타", "얼룩말"};
		String[] engWord = {"Cat", "Frog", "Buffalo", "Elephant", "Monkey", "Rabbit", "Tiger", "Lion", "Camel", "Zeber"};
		
		for(int i=0; i<korWord.length; i++) {
			dict.put(korWord[i], engWord[i]);
		}
		System.out.println(dict);
		
		// 3.
		System.out.println("◈ 한글 동물 단어를 입력하면 영어로 알려주는 프로그램입니다.");
		String yn = "";
		do {
			System.out.print("한글 동물 단어를 입력하세요: ");
			String kor = sc.next();
			String eng = dict.get(kor);
			if(eng != null) {
				System.out.printf("%s 영어 단어는 %s입니다.\n", kor, eng);
			}  else {
				System.out.printf("%s에 해당하는 영어 단어는 사전에 없습니다.\n", kor);
			}
			System.out.printf("%s의 영어 단어는 %s입니다.", kor, eng);
			
			System.out.print("계속해서 다른 단어를 찾아 볼까요? (Y/N)");
			yn = sc.next();
		} while(yn.charAt(0) == 'Y' || yn.charAt(0) == 'y');
		
		System.out.println("▣ 영어 동물 단어 맞추기 프로그랭밍을 종료하습니다. ");
		
	}
}

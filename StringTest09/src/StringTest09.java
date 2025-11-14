import java.util.Arrays;

public class StringTest09 {
	public static void main(String[] args) {
		// 17. split(구분자): 문자열을 구분자(seperator)로 분리하여 문자열의 배열로 만듦
		// - split(구분자, 분리할 문자열 개수): 문자열을 구분자로 개수만큼 분리하여 문자열의 배열로 만듬
		// - split(정규식을 사용한 구분자): 정규식을 구분자로 사용하여 문자열의 배열로 만듦
		// - 정규식을 사용할 수 있음.
		String animals = "사자,표범,치타,기린,코끼리,하이에나,하마,코뿔소,누,얼룩말";
		String[] words = animals.split(",");
		
		// 확장 for문
		for(String w : words) {
			System.out.println(w);
		}
		System.out.println("단어 개수: " + words.length);
		
		// 배열 확인
		System.out.println(Arrays.toString(words));
		System.out.println("------");
		
		String[] words2 = animals.split(",", 5);
		System.out.println(Arrays.toString(words2));
		
		// 기본 for문
		for(int i=0; i<words2.length; i++) {
			System.out.printf("words2[%d] = %s\n", i, words2[i]);
		}
		
		// 문제) 아래의 문자열을 단어로 분리하여 문자열의 배열로 저장하고, 확인하시오.
		String str1 = "twins/eagles|landers.giants wids*dinos,lions tigers bears&heros";
		
		// 방법1 - replace() -> 구분자를 모두 ,로 변경
		str1 = str1.replace("/", ",");
		str1 = str1.replace("|", ",");
		str1 = str1.replace(".", ",");
		str1 = str1.replace(" ", ",");
		str1 = str1.replace("*", ",");
		str1 = str1.replace("&", ",");
		System.out.println(str1);
		
		String[] base1 = str1.split(",");
				
		for(int i=0; i<base1.length; i++) {
			System.out.printf("[%2d] = %s\n", i, base1[i]);
		}
		System.out.println("---------");
		
		// 방법2 - replaceAll() -> 정규식을 사용하여 한꺼번에 ,로 변경
		String str2 = "twins/eagles|landers.giants wids*dinos,lions tigers bears&heros";
		str2 = str2.replaceAll("[/|. *&]", ",");
		System.out.println(str2);
		
		String[] base2 = str2.split(",");
		
		for(int i=0; i<base2.length; i++) {
			System.out.printf("[%2d] = %s\n", i, base2[i]);
		}
		System.out.println("---------");
		
		// 방법3 - split(정규식을 사용한 구분자)
		String str3 = "twins/eagles|landers.giants wids*dinos,lions tigers bears&heros";
		String[] base3 = str3.split("[/|. *,&]");
		
		for(int i=0; i<base3.length; i++) {
			System.out.printf("[%2d] = %s\n", i, base3[i]);
		}
		System.out.println("---------");
		
		// 18. String.join("연결기호", 문자열의 배열): 배열의 각 요소를 연결기호로 연결한 하나의 문자열로 만듦
		// - split()의 반대 기능
		String baseball = String.join("-");
		
		
		
		
		
	}
}

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

/*
문제)
1. 키는 이름, 값을 나이를 쌍으로 저장하는 HashMap인 map을 생성하시오.
2. 맵에 회원 데이터를 5명 저장하고, 확인하시오.
3. 키와 값에 대한 중복을 확인하시오.
4. 데이터를 수정하시오.
5. 데이터를 삭제하시오.
6. 3가지 방법으로 출력하시오.
*/


public class HashMapTest02 {
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		map.put("김준완", 35);
		map.put("차은우", 25);
		map.put("카리나", 22);
		map.put("박보영", 31);
		map.put("설경구", 50);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		
		
		map.put("차은우", 22); // 이름 중복 허용하지 않음. 나이로 변경됨
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		map.put("우영우", 31); // 나이 허용. 중복됨 
		System.out.println(map); 
		System.out.println("크기: " + map.size());
		
		map.remove("설경구"); // 키값 삭제시 전체 삭제
		System.out.println(map); 
		System.out.println("크기: " + map.size());
		
		map.remove("카리나", 22); // 키값 데이터 모두 같을때 전체 삭제
		System.out.println(map); 
		System.out.println("크기: " + map.size());
		
		// 출력 방법 1번 - Iterator + keyset()
		Set<String> keySet = map.keySet();
		Iterator<String> it = keySet.iterator();
		while(it.hasNext()) {
			String name = it.next();    // 키 - 이름
			Integer age = map.get(name); // 값 - 나이
			System.out.println(name + " : " + age);
		}
		System.out.println("--------");
		
		// 출력 방법 2번 - Iterator + entrySet()
		Set<Entry<String, Integer>> entrySet = map.entrySet();
		Iterator<Entry<String, Integer>> entryIt = entrySet.iterator();
		while(entryIt.hasNext()) {
			Entry<String, Integer> entry = entryIt.next();
			String name = entry.getKey();
			Integer age = entry.getValue();
			System.out.println(name + " : " + age);
		}
		System.out.println("--------");
		
		// 출력 방법 3번 - for-in + entrySet()
		Set<Entry<String, Integer>> entrySet2 = map.entrySet();
		for(Entry<String, Integer> entry : entrySet2) {
			String name = entry.getKey();
			Integer age = entry.getValue();
			System.out.println(name + " : " + age);
		}
		System.out.println("---------");
	 }
}

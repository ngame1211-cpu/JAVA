package test;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

/*
문제)
1. Student 클래스를 완성하시오
2. 키는 Student 객체, 값은 점수를 갖는 Hashmap인 map을 생성하시오
3. 맵에 5명의 데이터를 저장하시오
4. 키와 값에 대한 데이터의 중복을 확인하시오
5. 양석형 데이터를 삭제하시오
6. 안정원의 점수를 82로 수정하시오
7. 3가지 방법으로 출력하시오

 < 데이터 >
 123456, 이익준, 95
 123457, 김준완, 88
 123458, 채송화, 77
 123459, 양석형, 85
 123460, 안정원, 66
*/

public class HashMapTest04 {
	public static void main(String[] args) {
		// 2. 키는 Student 객체, 값은 점수를 갖는 Hashmap인 map을 생성하시오
		HashMap<Student, Integer> map = new HashMap<Student, Integer>();
		
		// 3. 맵에 5명의 데이터를 저장하시오
		map.put(new Student(123456, "이익준"), 95);
		map.put(new Student(123457, "김준완"), 88);
		map.put(new Student(123458, "채송화"), 77);
		map.put(new Student(123459, "양석형"), 85);
		map.put(new Student(123460, "안정원"), 66);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		// 4. 키와 값에 대한 데이터의 중복을 확인하시오
		map.put(new Student(123459, "양석형"), 72);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		map.put(new Student(123461, "김선영"), 66);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		// 모든값 중복 중복허용 -> 문제점
		// 문제점 - 키가 객체일 때 모든 멤버변수의 값이 동일할 때는 중복을 허용하지 않도록 해야 함.
		// 해결책 - Object의 hashCode(), equals() 메서드를 오버라이딩해야 함.
		
		// 키에 대한 중복 -> 키에 대한 값을 변경하는 방법으로 사용
		map.put(new Student(123458, "채송화"), 98);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		// 5. 양석형 데이터를 삭제하시오
		// - 키 중에서 일부분의 데이터를 알때 -> 양석형의 이름난 알고, 나이를 모를 때 
		int sno = 0;
		Set<Student> keySet = map.keySet();
		Iterator<Student> it = keySet.iterator();
		while(it.hasNext()) {
			Student s = it.next();
			if(s.getName().equals("양석형")) {
				sno = s.getSno();
				System.out.println("양석형의 학번: " + sno);
			}
		}
		
		// 삭제
		map.remove(new Student(sno, "양석형"));
		
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		// 6. 안정원의 점수를 82로 수정하시오
		// - 키 중에서 일부분의 데이터를 알때 -> 안정원의 이름만 알고, 학번을 모를 때
		sno = 0;
		Set<Student> keySet2 = map.keySet();
		Iterator<Student> it2 = keySet2.iterator();
		while(it2.hasNext()) {
			Student s = it2.next();
			if(s.getName().equals("안정원")) {
				sno = s.getSno();
				System.out.println("안정원의 학번: " + sno);
			}
		}
		
		// 멤버서는 중복 키를 허용하지 않고, 중복키를 입력하면, 새로 넣은 값으로 바뀌어줌
		map.put(new Student(sno, "안정원"), 82);
		System.out.println(map);
		System.out.println("크기: " + map.size());
		
		// 7-1 출력 방법 1번 Iterator + keySet()
		Set<Student> ketSet3 = map.keySet();
		Iterator<Student> it3 = ketSet3.iterator();
		while(it3.hasNext()) {
			Student s = it3.next();
			Integer age = map.get(s);
			System.out.println(s + " : " + age);
		}
		System.out.println("---------");
		
		// 7-2 Iterator + entrySet
		
		Set<Entry<Student, Integer>> entrySet = map.entrySet();
		Iterator<Entry<Student, Integer>> entryIt = entrySet.iterator();
		while(entryIt.hasNext()) {
			Entry<Student, Integer> entry = entryIt.next();
			Student s = entry.getKey();
			Integer age = entry.getValue();
			System.out.println(s + " : " + age);
		}
		System.out.println("---------");
		
		// 7-3 3번 - for-in + entrySet()
		Set<Entry<Student, Integer>> entrySet2 = map.entrySet();
		for(Entry<Student, Integer> entry : entrySet2) {
			Student s = entry.getKey();
			Integer age = entry.getValue();
			System.out.println(s + " : " + age);
		}
	}
}

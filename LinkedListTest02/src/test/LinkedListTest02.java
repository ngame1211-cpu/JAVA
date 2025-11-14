package test;

import java.util.Iterator;

import java.util.LinkedList;

import point.Point;

/*
문제)
1. 인스턴스 변수 x, y를 정수로 가지는 Point 클래스를 완성하시오.
2. Point 클래스에 생성자, setter/getter, toString() 메서드를 생성하시오
3. Point 객체를 저장하는 LinkedList인 list를 생성하시오.
4. 리스트에 Point 객체 5개를 저장하시오
5. 리스트에서 (10, 10) 데이터 뒤에 (11, 11)을 추가하시오.
6. 리스트에서 (40, 40) 데이터를 삭제하시오
7. 리스트에서 (50, 50) 데이터를 (55, 55)로 수정하시오
8. 리스트 맨 앞에 (1, 1) 데이터를 추가하시오.
9. 4가지 방법(3가지 for문과 Iterator)으로 출력하시오

- 기본 응용 : 가시적인 인덱스를 확인하여 사용할 때 
- 고급 응용 : 데이터 양이 많아서 인덱스를 확인할 수 없을때
*/
public class LinkedListTest02 {
	
	public static boolean compare(Point p1, Point p2) {
		return p1.getX() == p2.getX() && p1.getX() == p2.getX();
	}
	
	public static void main(String[] args) {
		// 3. 리스트 생성
		LinkedList<Point> list = new LinkedList<Point>();
		
		// 4. 리스트에 데이터를 추가 - 순차적인 추가
		for(int i=10; i<=100; i+=10) {
			list.add(new Point(i, i));
		}
		System.out.println(list);
		System.out.println("갯수: " + list.size());
		// 5. (10, 10) 뒤에 (11, 11)을 추가
		//list.add(1, new Point(11, 11));
		/*
		// 객체를 메서드를 사용하여 비교 -> 멤버 메서드가 아님 
		for(int i=0; i<list.size(); i++) {
			//Point p = list.get(i);
			//if(p.getX() == 11 && p.getY() == 11) {
			if(list.get(i).getX() == 10 && list.get(i).getY() == 10) {
				list.add(i+1, new Point(11, 11));
			}
		}
		*/
		// 객체를 메서드를 사용하여 비교 -> 멤버 메서드가 아님 -> 효율적인 방버이 아님, 매번 메서드를 정의하여야함
		/*
		for(int i=0; i<list.size(); i++) {
			if(compare(list.get(i), new Point(10, 10))) {
				list.add(i+1, new Point(11, 11));
			}
		}
		*/
		// 멤버 멤서드를 사용하여 비교 -> 가장 논리적인 방법 효율적인 방법
		list.add(new Point(10, 10));
		for(int i=0; i<list.size(); i++) {
			if(list.get(i).equals(new Point(10, 10))) {
				list.add(i+1, new Point(11, 11));
			}
		}
		System.out.println(list);
		System.out.println("갯수: " + list.size());
		
		// 6. (40, 40) 데이터 삭제
		// 리스트에서 삭제를 할 때는 뒤에서 해야함.
		// list.remove(4);
		for(int i=list.size()-1; i>=0; i--) {
			if(list.get(i).equals(new Point(40, 40))) {
				list.remove(i);
			}
		}
		System.out.println(list);
		System.out.println("갯수: " + list.size());
		
		// 7. (50, 50) 데이터를 (55, 55)로 수정
		// list.set(4, new Point(55, 55));
		for(int i=0; i<list.size(); i++) {
			if(list.get(i).equals(new Point(50, 50))) {
				list.set(i, new Point(55, 55));
			}
		}
		System.out.println(list);
		System.out.println("갯수: " + list.size());
		
		// 8. 맨 앞에 (1, 1) 데이터를 추가
		list.add(0, new Point(1, 1));
		// list.addFirst(new Point(1, 1)); // ArrayList, LinkedList 모두 사용 가능
		System.out.println(list);    	   // LinkedList 일 때만 사용 가능	
		System.out.println("갯수: " + list.size());
		
		// 9-1 기본 for문
		System.out.println("9-1. 기본 for문");
		for(int i=0; i<list.size(); i++) {
			System.out.println(list.get(i).toString());
		}
		// 9-2 for-in문
		System.out.println("9-2. for-in문");
		for(Point p : list) {
			System.out.println(p.toString());
		}
		
		// 9-3 forEach()문
		System.out.println("9-3. forEach()");
		list.forEach(i -> System.out.println(i));
		// 9-4 Iterator
		
		System.out.println("9-4. Iterator");
		Iterator<Point> it = list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next().toString());
		}
	}
}

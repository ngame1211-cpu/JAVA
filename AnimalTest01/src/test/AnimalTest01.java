package test;

import animal.Animal;
import animal.Cat;
import animal.Dog;


public class AnimalTest01 {
	public static void main(String[] args) {
		// 에러: 추상 클래스는 인스턴스를 만들 수 없다.
		//Animal a = new Animal("동물");
		
		// 문제) 다형성을 구현하여, 강아지 2마리와 고양이 2마리를 생성하고 출력하시오
		// 인스턴스 배열 1번
		/*
		Animal[] animals = new Animal[4];
		animals[0] = new Dog("해피", "푸들");
		animals[1] = new Dog("바둑이", "리트리버");
		animals[2] = new Cat("야옹이", 5);
		animals[3] = new Cat("샛별", 3);
		*/
		
		// 인스턴스 배열 2번
		Animal[] animals = new Animal[] {
				new Dog("해피", "푸들"),
				new Dog("바둑이", "리트리버"),
				new Cat("야옹이", 5),
				new Cat("샛별", 3),
		};
		// 출력 1번
		
		for(int i=0; i<animals.length; i++) {
			animals[i].introduce();
			System.out.println();
		}
		
		// 출력 2번
		
	}
}

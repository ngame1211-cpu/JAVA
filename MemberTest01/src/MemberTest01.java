/*
문제) 회원 클래스를 만들어 활용하시오.
1. 멤버변수는 이름(name), 회원번호(no), 나이(age)를 가진다.
2. 모든 매개변수를 초기화하는 생성자를 추가하시오.
3. 멤버변수는 private으로 선언하고, public으로 선언한 setter/getter 메서드를 추가하시오.
4. 멤버의 정보를 출력하는 메서드를 추가하시오. showMember()
5. Member 클래스에 대한 인스턴스를 3명 만들어 출력하시오.(main 메서드)

*/
class Member {
	private String name;
	private String no;
	private int age;
	
	public Member() {
		
	}
	
	public Member(String name, String no, int age) {
		this.name = name;
		this.no = no;
		this.age = age;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getName () {
		return name;
	}
	public String getNo () {
		return no;
	}
	public int getAge () {
		return age;
	}
	
	public void showMember() {
		System.out.printf("회원명: %s, 회원나이: %s, 나이: %d\n", name, no, age);
	}	
}

public class MemberTest01 {
	public static void main(String[] args) {
		Member m1 = new Member("이예림", "123456", 40);
		Member m2 = new Member("정유정", "789456", 41);
		Member m3 = new Member("김나예", "456123", 42);
		
		m1.showMember();
		m2.showMember();
		m3.showMember();	
	}
}

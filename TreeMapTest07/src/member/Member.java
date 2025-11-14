package member;



public class Member implements Comparable<Member> {
	private String no;
	private String name;
	private int age;
	
	// 생성자
	public Member(String no, String name, int age) {
		this.no = no;
		this.name = name;
		this.age = age;
	}
	
	// setter / getter 
	public void setNo(String no) {
		this.no = no;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getNo() {
		return no;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	// toString 
	public String toString() {
		return String.format("%s(%s, %d)", no, name, age);
	}

	@Override
	
	public int compareTo(Member m) {
		 if(this.no.compareTo(m.no) > 0) return 1;
		 else if(this.name.compareTo(m.no) < 0) return -1;
		 else return 0;
	}
}

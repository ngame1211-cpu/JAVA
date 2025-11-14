package member;



public class Member {
	private String no;
	private String name;
	
	// 생성자
	public Member(String no, String name) {
		this.no = no;
		this.name = name;
	}
	
	// setter / getter 
	public void setNo(String no) {
		this.no = no;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getNo() {
		return no;
	}
	
	public String getName() {
		return name;
	}
	
	// toString 
	public String toString() {
		return String.format("%s, %s", no, name);
	}
}
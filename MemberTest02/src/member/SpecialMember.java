package member;

// 자식 클래스
public class SpecialMember extends Member {
	private String privilege; // 특별혜택

	public SpecialMember(String name, String no, int age, String privilege) {
		super(name, no, age);
		this.privilege = privilege;
	}
	
	//setter
	public void setPrivilge(String privilege) {
		this.privilege = privilege;
	}
	
	// getter
	public String getPrivilge() {
		return privilege;
	}
	
	// 출력 메서드
	@Override
	public void showInfo() {
		super.showInfo();
		System.out.println("◎ 특별헤택:" + privilege);
	}
	
	@Override
	public String toString() {
		return super.toString() + ", 특별혜택: " + privilege;
	}
	
	@Override
	public String exercise() {
		System.out.println("◇ 1달에 1번씩 짐(Gym)을 마음껏 사용하실 수 있습니다.");
	}
}

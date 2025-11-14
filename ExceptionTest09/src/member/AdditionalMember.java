package member;

public class AdditionalMember extends Member {
	private int bonus;
	
	public AdditionalMember(String no, String name, int bonus) {
		super(no, name);
		this.bonus = bonus;
	}
}

package student;

public class Student {
	private String sno;  // 학번
	private String name;  // 이름
	private boolean fales;
	
	// 생성자
	public Student(String sno, String name) {
		this.sno = sno;
		this.name = name;
	}
	// setter // getter
	public void setSno(String sno) {
		this.sno = sno;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getSno() {
		return sno;
	}
	
	public String getName() {
		return name;
	}
	
	// toSting()
	public String toString() {
		return String.format("%s(%s)", sno, name);
	}
	
	
	@Override
	public int hashCode() {
		return (sno+name).hashCode();
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Student) {
			Student s = (Student)obj;
			return this.sno.equals(s.sno) && this.name == s.name;
		}
		return fales;
	}

}
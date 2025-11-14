package student;

public class Student {
		private String name;
		private int kor;
		private int eng;
		private int mat;
	
	public Student (String name, int kor, int eng, int mat) {
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setKor(int kor) {
		this.kor = kor;
	}
	
	public void setEng(int eng) {
		this.eng = eng;
	}
	
	public void setMet(int mat) {
		this.mat = mat;
	}
	
	public String getName() {
		return name;
	}
	
	public int getKor() {
		return kor;
	}
	
	public int getEng() {
		return eng;
	}
	
	public int getMat() {
		return mat;
	}
	
//	@Override
//	public void showInfo() {
//		
//	}
//	
//	@Override
//	public String toString() {
//		
//	}
}


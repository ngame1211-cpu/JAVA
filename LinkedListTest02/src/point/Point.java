package point;

public class Point {
	private int x;
	private int y;
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public void setY(int y) {
		this.y = y;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	// toString
	public String toString() {
		return String.format("(%d, %d)", x, y);
	}
	
	// 두 개의 Point를 비교하는 메서드
	// Object equals() 메서드를 오버라이딩
	public boolean equals(Point p) {
		return this.x == p.x && this.y == p.y;
	}
}

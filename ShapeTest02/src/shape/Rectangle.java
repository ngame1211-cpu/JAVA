package shape;

public class Rectangle extends AbstractSquare {
	
	public Rectangle(int width, int height) {
		super(width, height);
	}
	
	@Override
	public void draw() {
		for(int i=0; i<getHeight(); i++) {
			for(int j=0; j<getWidth(); j++) {
				System.out.println("*");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	@Override
	public String toString() {
		return "Rectangle (width: " + getWidth() + ", height: " + getHeight() + ")";
	}

	public String getArea() {
		// TODO Auto-generated method stub
		return null;
	}
	
}

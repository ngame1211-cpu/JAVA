package shape;

public class Parallelogram extends AbstractSquare{
	
	public Parallelogram(int width, int height) {
		super(width, height);
	}
	
	@Override
	public void draw() {
		for(int i=0; i<getHeight(); i++) {
			for(int j=0; j<getWidth()-i; j++) {
				System.out.println(" ");
			}
			for(int j=0; j<getWidth(); j++) {
				System.out.println(" ");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	@Override
	public String toString() {
		return "Parallelogram (width: " + getWidth() + ", height: " + getHeight() + ")";
	}
	
}


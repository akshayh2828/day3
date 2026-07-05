package primitivearray;

public class Point2D {
	private int x;
	private int y;
	public Point2D(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}
	public Point2D() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	public boolean samePointxyAxis(Point2D anotherAxis)
	{
		return this.x==anotherAxis.x && this.y==anotherAxis.y;
	}
	public String getDetails()
	{
		return "x="+x+"y="+y;
	}
	public double calculateDistance(Point2D anotherA) {
	    return Math.sqrt(
	            Math.pow(this.x - anotherA.x, 2) +
	            Math.pow(this.y - anotherA.y, 2)
	    );
	}

}

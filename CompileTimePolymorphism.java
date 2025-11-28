package polymorphism;


class AreaOfShapes{
	
	AreaOfShapes(int side) {
		
		System.out.println("area of sqaure " + side);
		area();
	}
	
	AreaOfShapes(int length, int breadth ) {
		
		System.out.println("area of rectangle " + length + " " + breadth);
		area();
	}
	
	AreaOfShapes (double radius , int d){
		
		System.out.println("area of radius " + radius);
	}
	
	AreaOfShapes (double r, int a, int b, int c){
		System.out.println("area of test " + r + a + b + c);
	}
	void area() {
		System.out.println("method called inside constructor method");
	}
}

public class CompileTimePolymorphism {

	public static void main(String[] args) {
		
		AreaOfShapes as = new AreaOfShapes(4);
		AreaOfShapes as1 = new AreaOfShapes(2,3);
		//AreaOfShapes as2 = new AreaOfShapes(4.5);
		AreaOfShapes as3 = new AreaOfShapes(4.5, 2, 3, 4);
		AreaOfShapes as4 = new AreaOfShapes(2.2 , 9);

	}

}


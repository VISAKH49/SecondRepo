package assignmentmethod2;

public class Calculation{
	
	// Method to find average of 3 integers
	public void average(int a, int b, int c) {
        int avg = (a + b + c) / 3;
        System.out.println("Average of integers: " + avg);
    }

	
    // Method to find average of 3 float numbers
    public void average(float x, float y, float z) {
        float avg = (x + y + z) / 3;
        System.out.println("Average of floats: " + avg);
    }

    
    // Method to find area of a circle
   public void area(double radius) {
        double area = 3.14159 * radius * radius;
        System.out.println("Area of circle: " + area);
    }

    
    // Method to find area of a rectangle
   public void area(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of rectangle: " + area);
    }

    
    // Method to find area of a square
   public void area(int side) {
        int area = side * side;
        System.out.println("Area of square: " + area);
    }

}

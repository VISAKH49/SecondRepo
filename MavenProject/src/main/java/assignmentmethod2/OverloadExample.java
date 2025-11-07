package assignmentmethod2;

public class OverloadExample {

	public static void main(String[] args) {
		
		Calculation obj = new Calculation();

        // Average calculations
        obj.average(10, 20, 30);
        obj.average(12.5f, 15.5f, 18.5f);

        System.out.println("-----------------------");

        // Area calculations
        obj.area(5.5);           // Circle
        obj.area(4.0, 6.0);      // Rectangle
        obj.area(5);             // Squ
	}

}

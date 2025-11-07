package aggregation;

public class ChildAggregation {
	String place;
	String state;
	ParentAggregation ref;
	
	public ChildAggregation(String place,String state, ParentAggregation ref) {
		
		this.place = place;
		this.state = state;
		this.ref = ref;
		
	}
	public void display()

	{
		System.out.println(place +" " + state );
		System.out.println(ref.age + " "+ ref.name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ParentAggregation pa= new ParentAggregation(12,"Visakh");
		ChildAggregation ca =new ChildAggregation("trivandum","kerala", pa);
		ca.display();
	}

}

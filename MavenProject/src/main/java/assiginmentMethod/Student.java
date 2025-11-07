package assiginmentMethod;

public class Student {

	public int mark1, mark2, mark3;  // instance variables

    // Constructor to initialize marks
    public Student(int mark1, int mark2, int mark3) {
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    // Method to calculate total marks and return it
  public int totalMarks() {
        return mark1 + mark2 + mark3;
    }

    // Method to find grade based on total
    public void findGrade() {
        int total = totalMarks();
        double average = total / 3.0;

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        if (average >= 81 && average <= 100)
            System.out.println("Grade: A");
        else if (average >= 71)
            System.out.println("Grade: B");
        else if (average >= 61)
            System.out.println("Grade: C");
        else if (average >= 40)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F (Fail)");

      
    }
}
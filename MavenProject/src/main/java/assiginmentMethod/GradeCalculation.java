package assiginmentMethod;

public class GradeCalculation {

	public static void main(String[] args) {
		
		Student s1 = new Student(78, 37, 58);
        Student s2 = new Student(99, 98, 56);

        System.out.println("Student 1:");
        s1.findGrade();

        System.out.println("Student 2:");
        s2.findGrade();
	}

}

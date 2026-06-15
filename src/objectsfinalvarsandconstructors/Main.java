package objectsfinalvarsandconstructors;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DateOfBirth dob1 = new DateOfBirth(15, 5, 2000);
		DateOfBirth dob2 = new DateOfBirth(22, 8, 1999);
		DateOfBirth dob3 = new DateOfBirth(10, 12, 2001);
		Student student1 = new Student("Alice", dob1, "alice@indianatech.edu", "123-456-7890", "Freshman", new String[]{"Math", "English"});	
		Student student2 = new Student("Bob", dob2, "bob@indianatech.edu", "234-567-8901", "Sophomore", new String[]{"Science", "History", "Art"});
		Student student3 = new Student("Charlie", dob3, "charlie@indianatech.edu", "345-678-9012", "Junior", new String[]{"Computer Science", "Philosophy", "Economics", "Psychology"});
		student1.printMe();
		student2.printMe();
		student3.printMe();
	}

}

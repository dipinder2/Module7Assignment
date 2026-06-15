package objectsfinalvarsandconstructors;
//Write a Java program that does the following:
//Define a Student class with the following properties: name, age, email, phone number, stage, and an array for up to six (6) registered courses. 
//Create a constructor that accepts all these properties as parameters and initializes the object. 
//Use the constructor to create three (3) Student objects, assigning each student a different number of courses.
//Add a method called printMe that neatly prints all the student's information, including their registered courses. 
//Submit a link to your assignment repository below. 
//

public class Student {
	private String name;
	private String email;
	private String phoneNumber;
	private String stage;
	private String[] registeredCourses;
	private DateOfBirth dateOfBirth;
	private static int studentCount = 0;
	
	public Student(String name, DateOfBirth dateOfBirth, String email, String phoneNumber, String stage, String[] registeredCourses) {
		this.name = name;
		this.dateOfBirth = dateOfBirth;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.stage = stage;
		this.registeredCourses = registeredCourses;
		studentCount++;
	}

	public void printMe() {
		System.out.println("Name: " + name);
		System.out.println("Date Of Birth: " + dateOfBirth.getFormattedDate());
		System.out.println("Email: " + email);
		System.out.println("Phone Number: " + phoneNumber);
		System.out.println("Stage: " + stage);
		System.out.println("Registered Courses:");
		for (String course : registeredCourses) {
			System.out.println("- " + course);
		}
	}
	public static int getStudentCount() {
		return studentCount;
	}
	
}

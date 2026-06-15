package objectsfinalvarsandconstructors;
//Update your code from the Module 7 Assignment: Objects, Final Variables, and Constructors such that it does the following:
//Create a DateOfBirth class and replace the age property in the Student class with a DateOfBirth object (using composition).
//Update the Student constructor so it receives a DateOfBirth object along with the other properties and initializes all fields. 
//Add a static counter variable in the Student class that increments each time a new student is created. 
//Implement one (1) or more static methods (e.g., to return or display the total number of created students).
//Create three (3) Student objects with different course counts and use printMe to display their full info. 
public class DateOfBirth {
	private int day;
	private int month;
	private int year;

	public DateOfBirth(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	public String getFormattedDate() {
		return String.format("%02d/%02d/%04d", day, month, year);
	}

}

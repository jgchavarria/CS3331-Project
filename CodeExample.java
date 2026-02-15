/*
	STUDENT NAMES: Jorge Chavarria, Jonathan Hoesley
*/

public class CodeExample {
	public static void main(String []args) {
		try {
			
			String Fullname = "Donald Duck";
			String password = "password12";
			String firstName = Fullname.split(" ")[0];
			String lastName = Fullname.split(" ")[1];
			 if (firstName.equals("Donald") && lastName.equals("Duck")) { // Change == to .equals() because it 
				 System.out.println("Aw, Phooey!");										// compares the charcaters inside the 
			 }																				// string
			 else { //CHANGE ELSE STATEMENT!!!
				 System.out.println(" You are the wrong person try it again..");
			 }
			 boolean qwer = false;
			 for (int i = 0; i<password.length(); i++) {
				// CHANGE IF STATEMENT!!!
				 if (Character.isDigit(password.charAt(i))) {  // This if statement searches for a character that is a digit
					 qwer = true;
					 break; // Ends the loop as soon as the digit is found
				 }
			 }
			 if(qwer ==true) {
				 System.out.println("Password is acceptable");
			 }else {
				 System.out.println("Password doesn't have any digits!");
			 }
			
		}catch(Exception e) {
			System.out.println("There's an error");
		}
	}

}
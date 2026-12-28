package guiHW2;

public class Password {
	public String validatePassword(String password) {
	    StringBuilder errors = new StringBuilder();
	    
	    boolean hasUpperCase = false;
	    boolean hasLowerCase = false;
	    boolean hasDigit = false;
	    boolean hasSpecialChar = false;
	    
	    // Define special characters
	    String specialCharacters = "!@#$%^&*(),.?\":{}|<>";

	    // Check each character in the password
	    for (char ch : password.toCharArray()) {
	        if (Character.isUpperCase(ch)) {
	            hasUpperCase = true;
	        } else if (Character.isLowerCase(ch)) {
	            hasLowerCase = true;
	        } else if (Character.isDigit(ch)) {
	            hasDigit = true;
	        } else if (specialCharacters.contains(Character.toString(ch))) {
	            hasSpecialChar = true;
	        }
	    }

	    // Check password length
	    if (password.length() < 8) {
	        errors.append("Password must be at least 8 characters long.\n");
	    }

	    // Check for uppercase letter
	    if (!hasUpperCase) {
	        errors.append("Password must contain at least one uppercase letter.\n");
	    }

	    // Check for lowercase letter
	    if (!hasLowerCase) {
	        errors.append("Password must contain at least one lowercase letter.\n");
	    }

	    // Check for a digit
	    if (!hasDigit) {
	        errors.append("Password must contain at least one number.\n");
	    }

	    // Check for special character
	    if (!hasSpecialChar) {
	        errors.append("Password must contain at least one special character.\n");
	    }

	    // If there are any errors, return them
	    if (errors.length() > 0) {
	        return errors.toString();
	    }

	    // If no errors, return "Valid"
	    return "Valid";
	}

	}
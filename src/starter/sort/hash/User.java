package starter.sort.hash;

import java.util.*;


import java.io.*;
import java.io.IOException;

public class User implements Comparable<User> {
	private String firstName;
	private String lastName;
	private String m_email;
	private int m_id;
	static private int m_count;
	static private CompareBy m_compareBy = CompareBy.FULLNAME;
	static private boolean m_reverse = false;

	enum CompareBy {
		FULLNAME, FIRSTNAME, LASTNAME, ID, EMAIL
	};

	// xxx 2-arg setter for comparison criteria
	static void setCompareBy(CompareBy c, boolean reverse) {
		// xxx your codes
		m_compareBy = c;
		m_reverse = reverse;
	}

	// xxx 1-arg setter for comparison criteria
	static void setCompareBy(CompareBy c) {
		// xxx your codes
		m_compareBy = c;
	}

	@Override
	public String toString() {
		StringBuilder a = new StringBuilder();
		a.append(String.format("%2d", getId()));
		a.append(" - ");
		a.append(String.format("%10s", getLastName()));
		a.append(", ");
		a.append(String.format("%-10s", getFirstName()));
		a.append(" - ");
		a.append(getEmail());
		return a.toString();

	}

	// CTOR
	public User(String firstName, String lastName, String email) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.m_email = email;
		m_id = m_count;
		m_count++;
	}

	// Getters
	public int getId() {
		return m_id;
	}

	// Getters
	public String getFirstName() {
		return firstName;
	}

	// Getters
	public String getLastName() {
		return lastName;
	}

	// Getters
	public String getFullName() {
		return lastName + ", " + firstName;
	}

	// Getters
	public String getEmail() {
		return m_email;
	}

	@Override
	public int compareTo(User user) {
	    int result = 0;
	    
	    switch (m_compareBy) {
	        case ID:
	            result = Integer.compare(this.m_id, user.m_id);
	            break;
	        case FIRSTNAME:
	            result = this.firstName.compareTo(user.firstName);
	            break;
	        case LASTNAME:
	            result = this.lastName.compareTo(user.lastName);
	            break;
	        case EMAIL:
	            result = this.m_email.compareTo(user.m_email);
	            break;
	        case FULLNAME:
	            result = this.getFullName().compareTo(user.getFullName());
	            break;
	    }

	    // Apply reverse order if necessary
	    return  m_reverse ? -result : result;
	}


	
	@Override
	public boolean equals(Object u) {
		return this.compareTo ( (User) u ) == 0 ; 
	}


	@Override
	public int hashCode() {
	    int result = 0;

	    switch (m_compareBy) {
	    	case ID:
	    		Integer id = getId();
	    		result = id.hashCode();
	    		break;
	    	case FIRSTNAME:
	    		result = firstName.hashCode();
	    		break;
	    	case LASTNAME:
	    		result = lastName.hashCode();
	    		break;
	    	case EMAIL:
	    		result = m_email.hashCode();
	    		break;
	    	case FULLNAME:
	    		String fullName = getFullName();
	    		result = fullName.hashCode();
	    		break;
	    }

	    return result;
	}


}

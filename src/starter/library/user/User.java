package starter.library.user;

import java.util.*;
import java.io.*;
import java.io.IOException;

public class User implements java.io.Serializable, Comparable<User> {
    private String firstName;
    private String lastName;
    private String email;
	private int    m_id;
    private String password;
	static  int    m_count = 0 ;
    private String m_libraryCardNum;
    private boolean m_isActive = true;


    @Override
    public String toString () {
       StringBuilder a = new StringBuilder();
            a.append(String.format ("%2d", getId() ) ) ;
            a.append(" - " ) ;
            a.append(getFullName() );
            a.append(" - " ) ;
            a.append(getEmail()  ) ;
        return a.toString();

    }
    public String toString ( UserFields field ) {
		String name = "";
        if ( field.equals(UserFields.FIRST_NAME) ) { 
            name = getFirstName();
        } else if ( field.equals( UserFields.LAST_NAME )  ) { 
            name = getLastName();
        } else if ( field.equals( UserFields.EMAIL)  ) { 
            name = getEmail();
        } else if ( field.equals( UserFields.ID ) ) { 
            name = "" + getId(); // convert int to String
        } 
		return name ;
	}
	
    public User() {
		m_id = m_count ;
		m_count ++;
	}

    public User(String firstName, String lastName, String email ) {
        super();

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
		m_id = m_count ;
		m_count ++;
    }

    public int getId() {
        return m_id;
    }

    public String getFullName() {
        return lastName + ", " + firstName;
    }

    // Getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String passwd) {
        this.password = passwd;
    }

    public void setActive (boolean b) {
        m_isActive  = b ;
    }

    public void setLibraryCardNum(String num) {
        this.m_libraryCardNum = num;
    }

	@Override
    public int compareTo(User user) {
            return getFullName().compareTo ( user.getFullName() );
    }
	@Override
	public boolean equals (Object u) { // inherited from Object
		return this.compareTo ( (User) u ) == 0 ; 
	}
	@Override
	public int hashCode () { // inherited from Object 
		return getFullName().hashCode();		
	}



}

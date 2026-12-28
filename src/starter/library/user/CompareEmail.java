package starter.library.user;

import java.util.* ;
public class CompareEmail extends Compare  {

	public CompareEmail () {
		// xxx  Your codes
		// hints: change UserFields.EMAIL  
		 super( UserFields.EMAIL, false );
	}
	public CompareEmail ( boolean reverse ) {
		// xxx  Your codes
		// hints: change UserFields.EMAIL  and  false
		super(UserFields.EMAIL, reverse );
        

	}

    @Override
    public int compare(User o1, User o2) {
        // xxx  Your codes
		// xxx break tie by comparing id
    	int emailCompare = o1.getEmail().compareTo(o2.getEmail());

        // If emails are the same, break tie by comparing user IDs
        if (emailCompare == 0) {
            return Integer.compare(o1.getId(), o2.getId());
        }

        return emailCompare;

    }
};


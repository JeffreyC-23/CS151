package starter.library.user;

import java.util.*;

public class CompareLastName extends Compare {

	public CompareLastName() {
		// xxx your code
		// hints: use UserFields. ...
		super(UserFields.LAST_NAME, false);
	}

	public CompareLastName(boolean reverse) {
		// xxx your code
		super(UserFields.LAST_NAME, reverse);
	}

	@Override
	public int compare(User o1, User o2) {
		// xxx your code
		// xxx compare last name
		// xxx break tie by comparing id
		int compareLastName = o1.getLastName().compareTo(o2.getLastName());

		// If first names are the same, break tie by comparing user IDs
		if (compareLastName == 0) {
			return Integer.compare(o1.getId(), o2.getId());
		}

		return compareLastName;
	}
};

package starter.library.user;

import java.util.*;

public class CompareFirstName extends Compare {

	public CompareFirstName() {
		// xxx your code
		// hints: change UserFields.EMAIL
		super(UserFields.FIRST_NAME, false);
	}

	public CompareFirstName(boolean reverse) {
		// xxx your code
		// hints: change UserFields.EMAIL and false
		super(UserFields.FIRST_NAME, reverse);
	}

	@Override
	public int compare(User o1, User o2) {
		// xxx your code
		// xxx break tie by comparing id
		int compareFirstName = o1.getFirstName().compareTo(o2.getFirstName());

		// If first names are the same, break tie by comparing user IDs
		if (compareFirstName == 0) {
			return Integer.compare(o1.getId(), o2.getId());
		}

		return compareFirstName;
	}
};

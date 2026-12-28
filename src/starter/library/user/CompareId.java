package starter.library.user;

import java.util.*;

public class CompareId extends Compare {

	public CompareId() {
		// xxx your code
		// hints: change UserFields.EMAIL
		super(UserFields.ID, false);
	}

	public CompareId(boolean reverse) {
		// xxx your code
		// hints: change UserFields.EMAIL and false
		super(UserFields.ID, reverse);
	}

	@Override
	public int compare(User o1, User o2) {
		// xxx your code
		return Integer.compare(o1.getId(), o2.getId());
	}
};

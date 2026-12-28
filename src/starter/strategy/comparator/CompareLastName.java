package starter.strategy.comparator;

import java.util.* ;
public class CompareLastName extends Compare             {
	private boolean reverse;

    public CompareLastName(boolean reverse) {
        this.reverse = reverse;
    }

    @Override
    public int compare(User u1, User u2) {
        // Compare the emails
        int comparisonResult = u1.getLastName().compareTo(u2.getLastName());
        
        // If reverse is true, invert the result
        return reverse ? -comparisonResult : comparisonResult;
    }
};


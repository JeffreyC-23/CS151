package starter.state.machine;


public class GumballMachine {
 
	State initialState;
	State finalState;
	State firstState;
	State secondState;
	State thirdState;
	State state;

	int m_steps = 0;
 
	public GumballMachine() {
		initialState = new InitialState(this);
		  finalState = new FinalState(this);
		  firstState = new FirstState(this);
		 secondState = new SecondState(this);
		  thirdState = new ThirdState(this);

		this.m_steps = 0;
		state = initialState ;
	}
 
	public void makeTransition(char x) {
		m_steps ++;
		state.makeTransition (x);
	}
 
	int getSteps() {
		return m_steps;
	}
 
	void testInput ( String str ) {
		m_steps = 0 ;
		state = initialState;
        for (int i=0; i < str.length(); ++i ) {
            char ch = str.charAt(i);
            makeTransition( ch );
        }
        String msg = (state == finalState)? "accepted": "rejected" ;

        StringBuffer result = new StringBuffer();
        result.append("The input ");
        result.append( str + " is " + msg + " by the machine in " + m_steps + " step(s)");
		System.out.println ( result );
	}

	void setState(State state) {
		this.state = state;
	}
    public State getState() {
        return state;
    }

    public State getInitialState() {
        return initialState ;
    }

    public State getFirstState() {
        return firstState ;
    }

    public State getSecondState() {
        return secondState ;
    }

    public State getThirdState() {
        return thirdState ;
    }

    public State getFinalState() {
        return finalState ;
    }

	@Override
	public String toString() {
		StringBuffer result = new StringBuffer();
		result.append("\n----- The Gumball Machine -----\n" );
		result.append("Functionality: Detect if a binary number has a pair of 1’s separated by odd number of symbols.\n" );

		return result.toString();
	}
}

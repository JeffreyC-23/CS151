package starter.state.pattern;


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
        state = initialState;	
        }

 
	public void makeTransition(char x) {
		state.makeTransition(x);
		m_steps++;
	}
 
	public int getSteps() {
		return m_steps;
	}
 
	public boolean testInput ( String str ) {
		state = initialState; 
        m_steps = 0;
        for (char c : str.toCharArray()) {
            if (c != '0' && c != '1') {
                return false;             
            }
            makeTransition(c);
        }
        return state == finalState;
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

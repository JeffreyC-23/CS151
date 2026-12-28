package starter.state.pattern;


/*
	xxx your code
	xxx implement  class FinalState
*/
public class FinalState implements State {
    GumballMachine gumballMachine;
 
    public FinalState(GumballMachine gumballMachine) {
    	this.gumballMachine = gumballMachine;
    }
       
	@Override
	public void makeTransition(char x) {
		gumballMachine.setState(this);
	}
 
}



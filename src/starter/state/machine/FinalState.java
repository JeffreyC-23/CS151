package starter.state.machine;

public class FinalState implements State {
    GumballMachine gumballMachine;

    public FinalState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void makeTransition(char x) {
        
    }
}

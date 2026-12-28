package starter.state.machine;

public class ThirdState implements State {
    GumballMachine gumballMachine;

    public ThirdState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void makeTransition(char x) {
        gumballMachine.setState(gumballMachine.getFinalState());
    }
}

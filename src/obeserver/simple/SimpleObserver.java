
package obeserver.simple;

public class SimpleObserver implements Observer {
	private int value;
	private String name;
	private Subject simpleSubject;
	
	public SimpleObserver(Subject simpleSubject, String name) {
		this.name = name;
		this.simpleSubject = simpleSubject;// xxx your codes
		this.simpleSubject.registerObserver(this);
	}
	
	@Override
	public String toString () {
		return "Observer " + name ;
	}

	@Override
	public void update(int value) {
		this.value = value;// xxx your codes
		display();
	}
	
	public void display() {
        System.out.println(this + " has Value: " + value);
	}
}

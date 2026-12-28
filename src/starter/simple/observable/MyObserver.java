package starter.simple.observable;

public class MyObserver implements Observer {

	private int m_value;            // data
	private Subject m_subject;  	// mandatory object
    private int m_id;	
    static private int m_count = 0;	
	
	public MyObserver(Subject subject) { // CTOR
		m_id = m_count ++;
		m_subject = subject;
		m_subject.registerObserver(this);// xxx your codes
	}
	
	@Override
	public void update(int value) {
		this.m_value = value;
        System.out.println(this + " has Value: " + m_value);
	}
	
	@Override 
	public String toString () {
        String name = this.getClass().getSimpleName();
		return  name + "_" + m_id;
	}

}

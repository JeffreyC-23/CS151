package iteratorHW6A;

import java.util.* ;

public class Channel implements Comparable<Channel> {

	private double 				m_frequency;
	private ChannelTypeEnum 	m_type;

    static private Comparator<Channel> m_comp ;
	
    static void setComparator ( Comparator<Channel> cmp ) {
		m_comp = cmp;
	}

	// CSTR
	public Channel(double freq, ChannelTypeEnum type){
		this.m_frequency=freq;
		this.m_type     =type;
	}

	@Override 
	public int compareTo ( Channel o ) {
		// xxx your codes
		// return m_comp.___xxx___ (this, o); // you must use m_comp
		return m_comp.compare(this, o);
	}

	@Override 
	public boolean equals ( Object o ) {
		// xxx your codes
		Channel that = (Channel) o;
		return compareTo(that)==0;
	}

	// getter
	public double getFrequency() {
		return m_frequency;
	}

	// getter
	public ChannelTypeEnum getType() {
		return m_type;
	}
	
	@Override
	public String toString(){
		return String.format ("Frequency=%5.1f, Type=%s",m_frequency,m_type);
	}
	
}

package iteratorHW6A;

import java.util.ArrayList;
import java.util.*;

public class ChannelCollection implements Iterable<Channel>  {
	ArrayList<Channel> m_channels = new ArrayList<Channel> ();

	public void addChannel(Channel c) {
		m_channels.add(c);
	}

	public void removeChannel(Channel c) {
		m_channels.remove(c);
	}

	// xxx add your code
	@Override
	public Iterator<Channel> iterator() {
		// xxx must sort first
		Collections.sort(m_channels );
		// xxx your code
		TreeSet <Channel> set = new TreeSet<>();
		set.addAll(m_channels);
		return m_channels.iterator(); // 
	}

	// xxx overloaded, not override
	
	public Iterator<Channel> iterator(ChannelTypeEnum type) {
		// xxx must sort first
		Collections.sort(m_channels );
		// xxx your code
		List<Channel> filtered = new ArrayList<>();
	    for (Channel c : m_channels) {
	        if (c.getType() == type) {
	            filtered.add(c);
	        }
	    }
		return filtered.iterator(); //
	}

}

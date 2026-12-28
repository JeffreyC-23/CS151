package iteratorHW6B;

import java.util.*;

//import iteratorHW6A.Channel;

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
		return m_channels.iterator();
	}

	// xxx overloaded, not override
	public Iterator<Channel> iterator(ChannelTypeEnum type) {
		return new ChannelIteratorImpl(type );
	}

	// xxx inner class
	private class ChannelIteratorImpl implements Iterator<Channel> {

		private List<Channel> new_channels;
		private int position = 0;

		public ChannelIteratorImpl(ChannelTypeEnum ty ) { // error showing: need a return statement
			new_channels = new ArrayList<>();
            for (Channel channel : m_channels) {
                if (channel.getType() == ty) { //type cannot be resolved to a  variable
                	new_channels.add(channel);
                }
            }
            // Sort the filtered channels
            Collections.sort(new_channels);
		}

		@Override
		public boolean hasNext() {
			// xxx your codes
            return position < new_channels.size();

		}

		@Override
		public Channel next() {
			// xxx your codes
			return new_channels.get(position++);
		}

	}
}

package iteratorHW6A;

import java.util.*;

public class Demo {

	static ChannelCollection m_channels = populateChannels();
	
    static Comparator<Channel> m_comp = (s,t)->{ // default comparator

		// xxx compare Type first, then compare Frequency if tie
		// your code
    	int typeComparison = s.getType().compareTo(t.getType());
    	if(typeComparison != 0) {
    		return typeComparison;
    	} else {
    		return Double.compare(s.getFrequency(), t.getFrequency());
    	}
    	
    };

	public static void main(String[] args) {
		for (int i=0;i<2;++i ) {
			Channel.setComparator (m_comp);
			test( ) ;
			m_comp = m_comp.reversed() ;
		}
	}
	public static void test( ) {

		String s = new String(new char[12]).replace('\0', '-');
		System.out.println( s + " ALL " + s);
		for (Channel c: m_channels ) {
			System.out.println(c);
		}

		for (ChannelTypeEnum type: ChannelTypeEnum.values() ) {
			System.out.println(s + type+ s);
			Iterator<Channel> iter = m_channels.iterator(type);
			while (iter.hasNext()) {
				Channel c = iter.next();
				System.out.println(c.toString());
			}
        }

	}

	private static ChannelCollection populateChannels() {
		ChannelCollection channels = new ChannelCollection ();
		channels.addChannel(new Channel(98.5, ChannelTypeEnum.ENGLISH));
		channels.addChannel(new Channel(99.5, ChannelTypeEnum.HINDI));
		channels.addChannel(new Channel(100.5, ChannelTypeEnum.FRENCH));
		channels.addChannel(new Channel(101.5, ChannelTypeEnum.ENGLISH));
		channels.addChannel(new Channel(102.5, ChannelTypeEnum.HINDI));
		channels.addChannel(new Channel(103.5, ChannelTypeEnum.FRENCH));
		channels.addChannel(new Channel(104.5, ChannelTypeEnum.ENGLISH));
		channels.addChannel(new Channel(105.5, ChannelTypeEnum.HINDI));
		channels.addChannel(new Channel(106.5, ChannelTypeEnum.FRENCH));
		return channels;
	}

}

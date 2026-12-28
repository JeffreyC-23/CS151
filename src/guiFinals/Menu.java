package guiFinals;

import java.util.Iterator;

public interface Menu extends Iterable <String> {
	public Iterator<String> createIterator();
}

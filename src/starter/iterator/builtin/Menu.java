package starter.iterator.builtin;

import java.util.Iterator;

public interface Menu extends Iterable <String> {
	public Iterator<String> createIterator();
}

package starter.iterator.builtin;

import java.util.Iterator;

public class DinerMenuIterator implements Iterator<String> {
	String[] list;     		// xxx must use Array
	int position = 0;     	// 
 
	public DinerMenuIterator(String[] list) {
		this.list = list;
	}
 
	@Override
	public String next() {
		// xxx your codes
		// xxx the iteration order must be the insertion order
        return list[position++];
    }

 
	@Override
	public boolean hasNext() {
        return position < list.length && list[position] != null;
    }

	
  
}

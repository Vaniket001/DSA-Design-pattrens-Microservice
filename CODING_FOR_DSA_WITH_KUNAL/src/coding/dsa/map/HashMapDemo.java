package coding.dsa.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<>();
		hm.put(101, "A");
		hm.put(102, "B");
		hm.put(103, "C");
		hm.put(104, "D");
		hm.put(105, "E");
		hm.put(106, "F");
		hm.put(107, "G");
		
		System.out.println(hm);
		
		@SuppressWarnings("unchecked")
		Entry<Integer, String> entries= (Entry<Integer, String>) hm.entrySet();
		
		Collection<String> values = hm.values();
		
		for(Entry<Integer, String> entry : hm.entrySet()) {
			System.out.print(entry+", ");
			System.out.print(entry.getKey() + ", ");
			System.out.println(entry.getValue());
		}
		
		Set<Integer> set = hm.keySet();
		
		for(Integer key : hm.keySet()) {
			System.out.println(key + ", " + hm.get(key));
		}

	}

}

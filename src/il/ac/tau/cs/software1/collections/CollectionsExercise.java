package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		if (mapsList != null) {
			Map<Character, Integer> result = new HashMap<>();
			Map<Character, Map<String, Integer>> counts = new HashMap<>();
			for (Map<Character, Set<String>> map : mapsList) {
				for (Character key : map.keySet()) {
					if (!counts.containsKey(key)) {
						counts.put(key, new HashMap<>());
						result.put(key, 0);
					 }
           			Map<String, Integer> frequencies = counts.get(key);
            		for (String value : map.get(key)) {
                		int count = frequencies.getOrDefault(value, 0) + 1;
                		frequencies.put(value, count);
                		if (count > result.get(key)) {
                    		result.put(key, count);
                		}
            		}
        		}
   			}
   			return result;
		}
		return null;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		if (lst != null) {
    		List<Integer> result = new ArrayList<>(lst);
    		Comparator<Integer> comparator = new Comparator<Integer>() {
        		@Override
        		public int compare(Integer a, Integer b) {
            		return Double.compare(Math.cos(a % p), Math.cos(b % p));
        		}
    		};
    		Collections.sort(result, comparator);
    		return result;
		}
		return null;
	}
}

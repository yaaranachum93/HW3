package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		HashMap<Character, HashMap<String, Integer>> helper = new HashMap<>();
		HashMap<Character, Integer> finalMap= new HashMap<>();
		for(int i = 0; i < mapsList.size(); i++){
			Map<Character, Set<String>> maps = mapsList.get(i);
			for(Character key : maps.keySet()){
				HashMap<String, Integer> inner = helper.get(key);
				int max = finalMap.getOrDefault(key, 0);
				if (inner == null)
					helper.put(key, new HashMap<String, Integer>());
				inner = helper.get(key);
				Set<String> mapSet = maps.get(key);
				for(String s : mapSet){
					int newVal = 1;
					if (inner.get(s) == null)
						inner.put(s, 1);
					else{
						newVal = inner.get(s) + 1;
						inner.replace(s, newVal);
					}
					if (newVal > max)
						max = newVal;
				}
				finalMap.put(key, max);
			}
		}
		return finalMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new Comparing(p));

		return result;
	}
	static class Comparing implements Comparator<Integer>{
		private int p;

		public Comparing(int p){
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			// TODO Auto-generated method stub
			double ma = Math.cos(a % p);
			double mb = Math.cos(b % p);
			if(ma == mb)
				return 0;
			else if (ma < mb)
				return -1;
			else
				return 1;

		}
	}
}

package combinatorics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PermutationUtils_DeVaney {
	
	// post: retun if there are duplicates in cycles
	public static<E> boolean noDuplicatesInCycles(Set<List<E>> cycles) {
		
		Set<E> valuesFound = new HashSet<E>();
		boolean RV = true;
		for(List<E> cycle : cycles) {
			for(E value : cycle) {
				if(valuesFound.contains(value)) {
					RV = false;
				} else {
					valuesFound.add(value);
				}
			}
		}
		return RV; 
	}
	
	// post: return wehter domain has each element in cycles
	public static<E> boolean domainContainsEachElementInEachCycle(Set<List<E>> cycles, Set<E> domain) {
		
		boolean RV = true;
		
		
		for(List<E> cycle : cycles) {
			for(E value : cycle) {
				if(domain.contains(value)) {
					continue; 
				} else {
					RV = false; 
				}
			}
		}
		return RV;
		
	}
	
	public static <E> List<E> getCycle(Permutation<E> permutation, E e) {
		List<E> RV = new ArrayList<>(); 
		
		List<E> cycle = new ArrayList<>(); // list to track values 
		
		E firstValue = e;// sets first value as e 
		E currentValue = firstValue; //starts at first value so it can hit every value needed 
		
		// loop that goes while the curretn value does not equal the current value 
		// changes current value before loop to its pair in map 
		do {
			cycle.add(currentValue);
			currentValue = permutation.getImage(currentValue); // moves the cureent value(key) to the value pair it holds 
		} while(!(currentValue.equals(firstValue)));
		
		RV = cycle; 
		
		return RV; 
		
	}
	
	// post: new permutation with cycles inverted 
	public static<E> Permutation<E> getInverse(Permutation<E> permutation) {
		Set<List<E>> cycles = new HashSet<>(); 
		Set<E> visited = new HashSet<>(); 
	
		
		for(E key : permutation.getDomain()) {
			// makes sure the value is not already been used 
			if(!visited.contains(key) ) {
				// creates a cycle using our method from earlier
				List<E> cycle = getCycle(permutation, key); 
				
				// reverses cycle using collections
				Collections.reverse(cycle);
				
				
				// adds cycle to cycles
				cycles.add(cycle); 
				
				//adds list into visitied 
				visited.addAll(cycle);
				
			}
		}
		return new PermutationImpl_DeVaney<>(cycles, permutation.getDomain());
		
	}
	
	// post: new permutation with cycles as only input
	// post RV = permutation1.getImage(permuttaion2.getimage(currentvalue)
	public static<E> Permutation<E> compose(Permutation<E> permutation1, Permutation<E> permutation2) {
		assert permutation1.getDomain().containsAll(permutation2.getDomain()) : "Domain of permutation 2 must equal domain of permutation1";
		
		Set<E> domain2 = permutation2.getDomain(); 
		Set<E> visited = new HashSet<>();
		Set<List<E>> cycles = new HashSet<>();
		
		
		for(E e : domain2) {
			if(visited.contains(e)) {
				continue;
			}
			List<E> cycle = new ArrayList<>();
			E currentValue = e;
			
			while(!visited.contains(currentValue)) {
				visited.add(currentValue);
				cycle.add(currentValue);
				currentValue = permutation1.getImage(permutation2.getImage(currentValue));
			}
			cycles.add(cycle);
		}
		
		Permutation<E> newComposition = new PermutationImpl_DeVaney<>(cycles);
		
		return newComposition;
		
	}
	
	// post: permutation contains one cycle
	public static<E> boolean isCyclic(Permutation<E> permutation) {
		
		boolean RV = false; 
		 
		Set<E> cycle = new HashSet<>(); 
		E firstValue = permutation.getDomain().iterator().next();//gets first value using a iterator
		E currentValue = firstValue; //starts at first value so it can hit every value 
		
		// loop that goes while the curretn value does not equal the current value 
		// changes current value before loop to its pair in map 
		do {
			cycle.add(currentValue);
			currentValue = permutation.getImage(currentValue); // moves the cureent value(key) to the value it holds
		} while(!(currentValue.equals(firstValue)));
			
		if(permutation.getDomain().size() == cycle.size())
		{
			RV = true;
		}
		
		return RV;
		
	}
	
}

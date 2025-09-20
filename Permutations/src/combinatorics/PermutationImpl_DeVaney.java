package combinatorics;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PermutationImpl_DeVaney<E> implements Permutation<E>
{
	// map instance varaible declaration
	private Map<E, E> permutationMap;
	private Set<E> domain;
	
	
	// pre: domain != null 
	// cycles != null
	// no duplicate values in cycles
	// each element in cycle is in domain
	
	// post: Map linking each cyle
	// 
	
	public PermutationImpl_DeVaney(Set<List<E>> cycles, Set<E> domain)
	{
		assert cycles != null || domain != null: "Cycles Cannot equal null"; 
		assert PermutationUtils_DeVaney.noDuplicatesInCycles(cycles) : "There are duplicates within the cycles"; 
		assert PermutationUtils_DeVaney.domainContainsEachElementInEachCycle(cycles, domain) : "The domain does contain all of the elements in the cycles";
		
		
		permutationMap = new HashMap<>(); 
		
		for(List<E> cycle : cycles) {
			for(int i = 0; i < cycle.size(); i++) {
				E key = cycle.get(i); // gets the current value of i as the key
				E value = cycle.get((i + 1) % cycle.size()); // gets the current value and adds one. However in order to make it so it loops back to the first value to connect it mods by the size.
				permutationMap.put(key, value); // adds pair into Map
				
			}
			
		}
		
		// check to make sure all values from domain are in cycle
		for(E key : domain) {
			if(!permutationMap.containsKey(key))
			{
				permutationMap.put(key, key); 
			}
		}
	
		this.domain = Set.copyOf(domain); // makes a copy of the domain set so it is immutable and cannot be hcanged 
		
	}
	
	// pre: cycles != null 
	// no duplicates in cycle
	
	// post: cyles in map form
	// domain based off values in cycle
	
	// second constructor only taking in cycles set
	public PermutationImpl_DeVaney(Set<List<E>> cycles) {
		assert cycles != null : "Cycles Cannot equal null"; 
		assert PermutationUtils_DeVaney.noDuplicatesInCycles(cycles) : "There are duplicates within the cycles"; 
		
		
		permutationMap = new HashMap<>(); 
		Set<E> tempDomain = new HashSet<>(); 
		
		for(List<E> cycle : cycles) {
			for(int i = 0; i < cycle.size(); i++) {
				E key = cycle.get(i); // gets the current value of i as the key
				E value = cycle.get((i + 1) % cycle.size()); // gets the current value and adds one. However in order to make it so it loops back to the first value to connect it mods by the size.
				permutationMap.put(key, value); // adds pair into Map
				
				tempDomain.add(key); 				
			}
		}
		
		this.domain = Set.copyOf(tempDomain);
	}
	// pre: permutation  map key set contains e 
	
	// post: RV = permutationMap.get(value)
	@Override
	public E getImage(E e)
	{
		
		assert permutationMap.containsKey(e) : "The value you entered is not in " + permutationMap.keySet(); // makes sure the key is present in the map
		E imageValue = permutationMap.get(e); // gets value from the permutation map based off provided key
	
		return imageValue;
	}
	
	//pre :
	
	// post: permutationMap = key
	
	@Override
	public E getPreImage(E e)
	{
		assert permutationMap.containsValue(e) : "The value you entered is not in the domain"; // makes sure the value is present in the map
		
		E RV = null; 
		
		for(E key : permutationMap.keySet()) { // goes through every key in the key set and checks if its value equals e
			if(e.equals(permutationMap.get(key))) {
				RV = key; 
			}
		}
		
		return RV; 
	}
	
	
	// pre: 
	
	// post: rv = domain
	
	@Override
	public Set<E> getDomain()
	{
		return domain; 
	}
	
	
	@Override 
	public String toString() {
		return "domain: " + domain + 
				"cycles: " + permutationMap;
		
	}
	
	@Override 
	public boolean equals(Object o) {
		 
		
		if(this == o) return true; 
		
		if(!(o instanceof PermutationImpl_DeVaney<?> other)) {
			return false;
		}
		
		return (this.permutationMap.equals(other.permutationMap) && domain.equals(other.domain));
		
				
		
		
	}
	
	@Override 
	public int hashCode() {
		return 31 * permutationMap.hashCode() + domain.hashCode(); 
	}
	
}
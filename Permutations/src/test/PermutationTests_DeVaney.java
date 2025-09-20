package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import combinatorics.Permutation;
import combinatorics.PermutationImpl_DeVaney;
import combinatorics.PermutationUtils_DeVaney;

public class PermutationTests_DeVaney
{
	private enum Vowel
	{
		A, E, I, O, U;
	}
	
	protected static <E> Permutation<E> getPermutation(Set<List<E>> cycles, Set<E> domain)
	{
		return new PermutationImpl_DeVaney<E>(cycles, domain);
	}
	
	protected static <E> Permutation<E> getPermutationCycle(Set<List<E>> cycles)
	{
		return new PermutationImpl_DeVaney<E>(cycles);
	}
	
	@Test
	public void vowelTest()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		
		Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
		
		Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
		
		Permutation<Vowel> p = getPermutation(cycles, domain);
		
		assertEquals(Vowel.E, p.getImage(Vowel.A));
		assertEquals(Vowel.U, p.getImage(Vowel.E));
		assertEquals(Vowel.A, p.getImage(Vowel.I));
		assertEquals(Vowel.O, p.getImage(Vowel.O));
		assertEquals(Vowel.I, p.getImage(Vowel.U));
		
		assertEquals(domain, p.getDomain());
	}
	
	@Test
	public void vowelTest2()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		List<Vowel> cycle_O = List.of(Vowel.O);
		
		Set<List<Vowel>> cycles = Set.of(cycle_UIAE, cycle_O);
		
		Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
		
		Permutation<Vowel> p = getPermutation(cycles, domain);
		
		assertEquals(Vowel.E, p.getImage(Vowel.A));
		assertEquals(Vowel.U, p.getImage(Vowel.E));
		assertEquals(Vowel.A, p.getImage(Vowel.I));
		assertEquals(Vowel.O, p.getImage(Vowel.O));
		assertEquals(Vowel.I, p.getImage(Vowel.U));
		
		assertEquals(domain, p.getDomain());

		List<Vowel> cycle_UIAE2 = List.of(Vowel.A, Vowel.E, Vowel.U, Vowel.I);
		
		Set<List<Vowel>> cycles2 = Set.of(cycle_UIAE2);
		
		Permutation<Vowel> p2 = getPermutation(cycles2, domain);
		
		assertEquals(Vowel.E, p2.getImage(Vowel.A));
		assertEquals(Vowel.U, p2.getImage(Vowel.E));
		assertEquals(Vowel.A, p2.getImage(Vowel.I));
		assertEquals(Vowel.O, p2.getImage(Vowel.O));
		assertEquals(Vowel.I, p2.getImage(Vowel.U));
		
		assertEquals(domain, p2.getDomain());
		
		assertEquals(p, p2);
	}
	
	@Test(expected=AssertionError.class)
	public void vowelTest_DomainDoesntContainEachElementInEachCycle()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);

		Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
		
		Set<Vowel> domain = Set.of(Vowel.A);
		
		getPermutation(cycles, domain);
	}
	
	@Test(expected=AssertionError.class)
	public void vowelTest_CyclesOverlap()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		List<Vowel> cycle_EU = List.of(Vowel.E, Vowel.U);

		Set<List<Vowel>> cycles = Set.of(cycle_UIAE, cycle_EU);

		Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
		
		getPermutation(cycles, domain);
	}
	
	@Test
    public void testGetPreImage() {
        List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);

        Permutation<Vowel> p = getPermutation(cycles, domain);

        assertEquals(Vowel.U, p.getPreImage(Vowel.I));
        assertEquals(Vowel.I, p.getPreImage(Vowel.A));
        assertEquals(Vowel.A, p.getPreImage(Vowel.E));
        assertEquals(Vowel.O, p.getPreImage(Vowel.O)); // fixed point
    }

    @Test
    public void testGetInverse() {
        List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);

        Permutation<Vowel> p = getPermutation(cycles, domain);
        Permutation<Vowel> inverse = PermutationUtils_DeVaney.getInverse(p);
        

        for (Vowel x : domain) {
            assertEquals(x, inverse.getImage(p.getImage(x)));
        }
    }

    @Test
    public void testGetCycle() {
        List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);

        Permutation<Vowel> p = getPermutation(cycles, domain);

        List<Vowel> cycle = PermutationUtils_DeVaney.getCycle(p, Vowel.A);
        assertEquals(List.of(Vowel.A, Vowel.E, Vowel.U, Vowel.I), cycle);

        List<Vowel> cycleO = PermutationUtils_DeVaney.getCycle(p, Vowel.O);
        assertEquals(List.of(Vowel.O), cycleO); // single-element cycle
    }

    @Test
    public void testIsCyclic() {
        List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.U); // exclude O
        Permutation<Vowel> p = getPermutation(cycles, domain);
        assertTrue(PermutationUtils_DeVaney.isCyclic(p));

        domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U); // include O as fixed point
        p = getPermutation(cycles, domain);
        assertFalse(PermutationUtils_DeVaney.isCyclic(p));
    }
    
    @Test
    public void testCompose2() {
        // Permutation 1: (A E I)
        List<Vowel> cycle1 = List.of(Vowel.A, Vowel.E, Vowel.I);
        Set<List<Vowel>> cycles1 = Set.of(cycle1);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
        Permutation<Vowel> p1 = getPermutation(cycles1, domain);

        // Permutation 2: (U I A E)
        List<Vowel> cycle2 = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles2 = Set.of(cycle2);
        Permutation<Vowel> p2 = getPermutation(cycles2, domain);

        Permutation<Vowel> composed = PermutationUtils_DeVaney.compose(p1, p2);

        // Check composition: composed(x) = p1(p2(x))
        for (Vowel v : domain) {
            assertEquals(p1.getImage(p2.getImage(v)), composed.getImage(v));
        }
    }
    
    @Test
    public void testNormalVowels() {
        List<Vowel> cycle = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
        Permutation<Vowel> p = getPermutation(cycles, domain);

        assertEquals(Vowel.E, p.getImage(Vowel.A));
        assertEquals(Vowel.U, p.getImage(Vowel.E));
        assertEquals(Vowel.I, p.getImage(Vowel.U));
        assertEquals(Vowel.O, p.getImage(Vowel.O)); // fixed point
    }

    @Test
    public void testSingleElementCycle() {
        List<Vowel> cycle = List.of(Vowel.O);
        Set<List<Vowel>> cycles = Set.of(cycle);
        Set<Vowel> domain = Set.of(Vowel.O);
        Permutation<Vowel> p = getPermutation(cycles, domain);
        assertEquals(Vowel.O, p.getImage(Vowel.O));
        assertTrue(PermutationUtils_DeVaney.isCyclic(p));
    }

    @Test
    public void testEmptyCycles() {
        Set<List<Vowel>> cycles = Set.of();
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I);
        Permutation<Vowel> p = getPermutation(cycles, domain);

        for (Vowel v : domain) {
            assertEquals(v, p.getImage(v)); // all fixed points
        }
    }

    @Test
    public void testComposeNormal() {
        List<Vowel> c1 = List.of(Vowel.A, Vowel.E, Vowel.I);
        Set<List<Vowel>> cycles1 = Set.of(c1);
        List<Vowel> c2 = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles2 = Set.of(c2);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);

        Permutation<Vowel> p1 = getPermutation(cycles1, domain);
        Permutation<Vowel> p2 = getPermutation(cycles2, domain);
        Permutation<Vowel> composed = PermutationUtils_DeVaney.compose(p1, p2);

        for (Vowel v : domain) {
            assertEquals(p1.getImage(p2.getImage(v)), composed.getImage(v));
        }
    }

    @Test
    public void testComposeWithFixedPoint() {
        List<Vowel> c1 = List.of(Vowel.A, Vowel.E);
        List<Vowel> c2 = List.of(Vowel.E, Vowel.A);
        Set<List<Vowel>> cycles1 = Set.of(c1);
        Set<List<Vowel>> cycles2 = Set.of(c2);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I); // I is fixed

        Permutation<Vowel> p1 = getPermutation(cycles1, domain);
        Permutation<Vowel> p2 = getPermutation(cycles2, domain);
        Permutation<Vowel> composed = PermutationUtils_DeVaney.compose(p1, p2);

        assertEquals(Vowel.I, composed.getImage(Vowel.I)); // fixed point stays fixed
    }

    @Test
    public void testGetInverse2() {
        List<Vowel> cycle = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);

        Permutation<Vowel> p = getPermutation(cycles, domain);
        Permutation<Vowel> inv = PermutationUtils_DeVaney.getInverse(p);

        for (Vowel x : domain) {
            assertEquals(x, inv.getImage(p.getImage(x)));
        }
    }

    @Test
    public void testGetPreImageAndFixedPoints() {
        List<Vowel> cycle = List.of(Vowel.A, Vowel.E);
        Set<List<Vowel>> cycles = Set.of(cycle);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I); // I fixed
        Permutation<Vowel> p = getPermutation(cycles, domain);

        assertEquals(Vowel.A, p.getPreImage(Vowel.E));
        assertEquals(Vowel.E, p.getPreImage(Vowel.A));
        assertEquals(Vowel.I, p.getPreImage(Vowel.I)); // fixed point
    }

    @Test
    public void testIsCyclicAndNonCyclic() {
        List<Vowel> cycle = List.of(Vowel.A, Vowel.E, Vowel.I, Vowel.U);
        Set<List<Vowel>> cycles = Set.of(cycle);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.U); // no fixed points
        Permutation<Vowel> p = getPermutation(cycles, domain);
        assertTrue(PermutationUtils_DeVaney.isCyclic(p));

        domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U); // O fixed point
        p = getPermutation(cycles, domain);
        assertFalse(PermutationUtils_DeVaney.isCyclic(p));
    }

    @Test
    public void testEqualsAndHashCodeRandom() {
        List<Vowel> c1 = List.of(Vowel.A, Vowel.E, Vowel.I);
        List<Vowel> c2 = List.of(Vowel.I, Vowel.A, Vowel.E); // rotated cycle
        Set<List<Vowel>> cyclesA = Set.of(c1);
        Set<List<Vowel>> cyclesB = Set.of(c2);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I);

        Permutation<Vowel> pA = getPermutation(cyclesA, domain);
        Permutation<Vowel> pB = getPermutation(cyclesB, domain);

        assertEquals(pA, pB);
        assertEquals(pA.hashCode(), pB.hashCode());
    }

    @Test
    public void testRandomBizarreCycles() {
        // Multiple small cycles with overlapping fixed points
        List<Vowel> c1 = List.of(Vowel.A, Vowel.I);
        List<Vowel> c2 = List.of(Vowel.E, Vowel.U);
        Set<List<Vowel>> cycles = Set.of(c1, c2);
        Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U); // O is fixed
        Permutation<Vowel> p = getPermutation(cycles, domain);

        // Check images
        assertEquals(Vowel.I, p.getImage(Vowel.A));
        assertEquals(Vowel.A, p.getImage(Vowel.I));
        assertEquals(Vowel.U, p.getImage(Vowel.E));
        assertEquals(Vowel.E, p.getImage(Vowel.U));
        assertEquals(Vowel.O, p.getImage(Vowel.O)); // fixed point
    }

    @Test
    public void testLargeCycleBizarre() {
        List<Integer> cycle = new ArrayList<>();
        for (int i = 0; i < 100; i++) cycle.add(i);
        Set<List<Integer>> cycles = Set.of(cycle);
        Set<Integer> domain = new HashSet<>(cycle);

        Permutation<Integer> p = new PermutationImpl_DeVaney<>(cycles, domain);

        for (int i = 0; i < 99; i++) {
            assertEquals(i + 1, p.getImage(i).intValue());
        }
        assertEquals(0, p.getImage(99).intValue()); // wrap around
    }
    
    @Test (expected = AssertionError.class)
    public void testCycleValueNull() {
    	Permutation<Integer> p = new PermutationImpl_DeVaney<>(null);
    	
    	
    }
    
    @Test()
	public void noDomainPermutation()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		List<Vowel> cycle_O = List.of(Vowel.O);
		
		Set<List<Vowel>> cycles = Set.of(cycle_UIAE, cycle_O);
				
		Permutation<Vowel> p = getPermutationCycle(cycles);
	}
	
	@Test()
	public void notCyclical()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		List<Vowel> cycle_O = List.of(Vowel.O);
		
		Set<List<Vowel>> cycles = Set.of(cycle_UIAE, cycle_O);
				
		Permutation<Vowel> p = getPermutationCycle(cycles);
		
		assertEquals(false, PermutationUtils_DeVaney.isCyclic(p));
	}
	
	@Test()
	public void isCyclical()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A, Vowel.E);
		
		Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
				
		Permutation<Vowel> p = getPermutationCycle(cycles);
		
		assertEquals(true, PermutationUtils_DeVaney.isCyclic(p));
	}

	
	@Test()
	public void getCycle()
	{
		List<Vowel> cycle_UIAE = List.of(Vowel.U, Vowel.I, Vowel.A);
		List<Vowel> cycle_EO = List.of(Vowel.E, Vowel.O);

		Set<List<Vowel>> cycles = Set.of(cycle_UIAE, cycle_EO);
				
		Permutation<Vowel> p = getPermutationCycle(cycles);
		
		assertEquals(cycle_UIAE, PermutationUtils_DeVaney.getCycle(p, Vowel.U));
		assertEquals(cycle_EO, PermutationUtils_DeVaney.getCycle(p, Vowel.E));
	}
	
	@Test()
	public void testCompose()
	{
	    List<Vowel> cycle1 = List.of(Vowel.U, Vowel.E, Vowel.O);
	    Set<List<Vowel>> cycles1 = Set.of(cycle1);
	    Permutation<Vowel> p1 = new PermutationImpl_DeVaney<>(cycles1);

	    List<Vowel> cycle2 = List.of(Vowel.U, Vowel.O, Vowel.E);
	    Set<List<Vowel>> cycles2 = Set.of(cycle2);
	    Permutation<Vowel> p2 = new PermutationImpl_DeVaney<>(cycles2);

	    // Compose p1 after p2
	    Permutation<Vowel> composed = PermutationUtils_DeVaney.compose(p1, p2);
	    
	    assertEquals(Vowel.U, composed.getImage(Vowel.U));
	    assertEquals(Vowel.E, composed.getImage(Vowel.E));
	    assertEquals(Vowel.O, composed.getImage(Vowel.O));
	}
	
	@Test()
	// Need to figure out what happens when given an empty domain
	public void empty_domain()
	{
		List<Vowel> cycle_UIAE = List.of();

		Set<List<Vowel>> cycles = Set.of(cycle_UIAE);
		
		Set<Vowel> domain = Set.of();
		
		Permutation<Vowel> p =  getPermutation(cycles, domain);
	}
	
	@Test()
	public void short_cycles()
	{
		List<Vowel> cycle_U = List.of(Vowel.U);
		List<Vowel> cycle_E = List.of(Vowel.E);
		List<Vowel> cycle_A = List.of(Vowel.A);
		List<Vowel> cycle_I = List.of(Vowel.I);


		Set<List<Vowel>> cycles = Set.of(cycle_U, cycle_E, cycle_A, cycle_I);

		Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.U);
		
		Permutation<Vowel> p =  getPermutation(cycles, domain);
	}
	
	@Test()
	public void multiple_missing_cycle_parts()
	{
		List<Vowel> cycle_UIA = List.of(Vowel.U, Vowel.I, Vowel.A);

		Set<List<Vowel>> cycles = Set.of(cycle_UIA);

		Set<Vowel> domain = Set.of(Vowel.A, Vowel.E, Vowel.I, Vowel.O, Vowel.U);
		
		Permutation<Vowel> p2 =  getPermutation(cycles, domain);
	}
	
	
}


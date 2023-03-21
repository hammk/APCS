package arrayListAscend;

import java.util.ArrayList;

/**
 * modified by author
 * @author humzahkha0143
 *
 */
public class InsertionSorter
{
	
	/**
 	*Constructs an insertion sorter.
 	*@param anArray the array to sort
	*/
	public InsertionSorter(ArrayList<Integer> anArray)
	{
		a = anArray;
	}
	/**
	 *Sorts the array managed by this insertion sorter.
	 */
	public void sort()
	{
		for (int i = 1; i < a.size(); i ++)
		{
			int next = a.get(i);
			// Find the insertion location
			// Move all larger elements up
			int j = i;
			while (j > 0 && a.get(j - 1) > next)
			{
			    a.set(j, a.get(j - 1));
				j--;
			}
			// Insert the element
			a.set(j, next);
		}
	}
	private ArrayList<Integer> a;
}
// LinkedNumberSequence.java

/****************************************************************

LinkedNumberSequence represents a sequence of real numbers.
Such a sequence is defined by the interface NumberSequence.
The class uses linked nodes to store the numbers in the sequence.

Author
Fadil Galjic

****************************************************************/

public class LinkedNumberSequence implements NumberSequence
{
	private class Node
	{
		public double number;
		public Node next;

		public Node (double number)
		{
			this.number = number;
			next = null;
		}
	}

	// the first node in the node-sequence
    private Node first;

    // create the sequence
    public LinkedNumberSequence (double[] numbers)
    {
		if (numbers.length < 2)
		    throw new IllegalArgumentException("not a sequence");

        first = new Node(numbers[0]);
        Node n = first;
		for (int i = 1; i < numbers.length; i++)
		{
			n.next = new Node(numbers[i]);
			n = n.next;
		}
	}

    // toString returns the character string representing this
    // sequence
	public String toString ()
	{
		String s = "";
		Node n = first;
		while (n.next != null)
		{
		    s = s + n.number + ", ";
		    n = n.next;
		}
		s = s + n.number;

		return s;
	}


    public int length()
	{
		Node n = first;
		int index = 0;
		while (n.next != null)
		{
			index += 1;
			n = n.next;
		}
		int length = index + 1;
		return length;
	}

	public double upperBound()
	{
		Node n = first;
		double upper = 0;
		while (n.next != null)
		{
			if (n.number > upper)
			{
				upper = n.number;
			}
			n = n.next;
		}
		return upper;
	}

	public double lowerBound()
	{
		Node n = first;
		double lower = n.number;
		n = n.next;
		while (n.next != null)
		{
			if (n.number < lower)
			{
				lower = n.number;
			}
			n = n.next;
		}
		return lower;
	}

	public double numberAt(int position) throws IndexOutOfBoundsException
	{
		Node n = first;
		if (length() <= position || position < 0)
		{
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		for (int i = 0; i < length(); i++)
		{
			if (i == position)
			{
				break; // ends the loop as well
			}
			n = n.next;
		}
		return n.number;
	}

	public int positionOf(double number)
	{
		Node n = first;
		for (int i = 0; i < length(); i++)
		{
			if (n.number == number)
			{
				return i;
			}
			n = n.next;
		}
		return -1; // number not found
	}

	public boolean isIncreasing()
	{
		Node n = first;
		for (int i = 0; i < length() - 1; i++)
		{
			if (n.number >= n.next.number)
			{
				return false;
			}
			n = n.next;
		}
		return true; // only if the whole loop is executed
	}

	public boolean isDecreasing()
	{
		Node n = first;
		for (int i = 0; i < length() - 1; i++)
		{
			if (n.number <= n.next.number)
			{
				return false;
			}
			n = n.next;
		}
		return true;
	}

	public boolean contains(double number)
	{
		if (positionOf(number) != -1)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	public void add(double number)
	{
		Node n = first;
		while (n.next != null)
		{
			n = n.next; // get to the end of the sequence
		}
		n.next = new Node(number);
	}

	public void insert(int position, double number) throws IndexOutOfBoundsException
	{
		if (position > length() || position < 0)
		{
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		Node n = first;
		if (position == 0)
		{
			Node newFirst = new Node(number);
			newFirst.next = first;
			first = newFirst;
		}
		else
		{
			for (int i = 0; i < length(); i++)
			{
				if (i == position - 1)
				{
					Node newNode = new Node(number);
					newNode.next = n.next; // first modify the new node and then the old one
					n.next = newNode;
					break;
				}
				n = n.next;
			}
		}
	}

	public void removeAt(int position) throws IndexOutOfBoundsException, IllegalStateException
	{
		if (length() <= 2)
		{
			throw new IllegalStateException("The sequence only has 2 numbers");
		}
		if (position >= length() || position < 0)
		{
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		Node n = first;
		if (position == 0)
		{
			first = first.next; // remove the first node
		}
		else
		{
			for (int i = 0; i < length(); i++)
			{
				if (i == position - 1)
				{
					n.next = n.next.next; // skips the node at the given position
					break;
				}
				n = n.next;
			}
		}
		
	}

	public double[] asArray()
	{
		double[] array = new double[length()];
		Node n = first;
		for (int i = 0; i < length(); i++)
		{
			array[i] = n.number;
			n = n.next;
		}
		return array;
	}
}
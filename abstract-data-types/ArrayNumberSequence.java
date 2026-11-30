// ArrayNumberSequence.java

/****************************************************************

ArrayNumberSequence represents a sequence of real numbers.
Such a sequence is defined by the interface NumberSequence.
The class uses an array to store the numbers in the sequence.

Author
Fadil Galjic

****************************************************************/

public class ArrayNumberSequence implements NumberSequence
{
	// numbers in the sequence
    private double[] numbers;

    // create the sequence
    public ArrayNumberSequence (double[] numbers)
    {
		if (numbers.length < 2)
		    throw new IllegalArgumentException("not a sequence");

		this.numbers = new double[numbers.length];
		for (int i = 0; i < numbers.length; i++)
		    this.numbers[i] = numbers[i];
	}

    // toString returns the character string representing this
    // sequence
	public String toString ()
	{
		String s = "";
		for (int i = 0; i < numbers.length - 1; i++)
		    s = s + numbers[i] + ", ";
		s = s + numbers[numbers.length - 1];

		return s;
	}

	// returns the length of the Sequence
    public int length()
	{
		return numbers.length;
	}

	// returns the upper bound of the Sequence
	public double upperBound()
	{
		double upper = numbers[0];
		for (int i = 1; i < numbers.length; i++)
		{
			if (numbers[i] > upper)
			{
				upper = numbers[i];
			}
		}
		return upper;
	}

	// returns the lower bound of the Sequence
	public double lowerBound()
	{
		double lower = numbers[0];
		for (int i = 1; i < numbers.length; i++)
		{
			if (numbers[i] < lower)
			{
				lower = numbers[i];
			}
		}
		return lower;
	}

	// returns the number at the given position in the Sequence
	public double numberAt(int position) throws IndexOutOfBoundsException
	{
		return numbers[position];
	}

	// returns the position of a given number in the Sequence
	// can also be used to check if a number is in the Sequence
	public int positionOf(double number)
	{
		for (int i = 0 ; i < numbers.length; i++)
		{
			if (numbers[i] == number)
			{
				return i; // function returns here and the further code is not executed
			}
		}
		return -1; // executed only if the number is not found
	}

	// returns true if the sequence is increasing
	public boolean isIncreasing()
	{
		for (int i = 0; i < numbers.length - 1; i++) // length-1 so we don't go out of bound
		{
			if (numbers[i] >= numbers[i + 1])
			{
				return false; // sequence not increasing
			}
		}
		return true;
	}

	// returns true if the sequence is decreasing
	public boolean isDecreasing()
	{
		for (int i = 0; i < numbers.length - 1; i++) // length-1 so we don't go out of bound
		{
			if (numbers[i] <= numbers[i + 1])
			{
				return false; // sequence not decreasing
			}
		}
		return true;
	}

	public boolean contains(double number)
	{
		if (positionOf(number) != -1)
		{
			return true;
		}
		return false; 
	}

	// adds a number to the end of the sequence
	public void add(double number)
	{
		double[] update = new double[numbers.length + 1];
		for (int i = 0; i < update.length; i++)
		{
			if (i < numbers.length) // copy until the last position in numbers
			{
				update[i] = numbers[i];
			}
			else 
			{
				update[i] = number; // add the number at the end
			}
		}
		numbers = update;
	}

	// inserts a number at a specific position in the sequence
	public void insert(int position, double number) throws IndexOutOfBoundsException
	{
		double[] update = new double[numbers.length + 1];
		for (int i = 0; i < update.length; i++)
		{
			if (i < position) 
			{
				update[i] = numbers[i];
			}
			else if (i == position)
			{
				update[i] = number;
			}
			else if (i > position)
			{
				update[i] = numbers[i - 1]; 
			}
		}
		numbers = update;
	}

	// removes a number at a specific position in the Sequence
	public void removeAt(int position) throws IndexOutOfBoundsException, IllegalStateException
	{
		if (numbers.length <= 2)
		{
			throw new IllegalStateException("The sequence only has 2 numbers");
		}
		double[] update = new double[numbers.length - 1];
		for (int i = 0; i < numbers.length; i++)
		{
			if (i < position)
			{
				update[i] = numbers[i];
			}
			else if (position < i)
			{
				update[i - 1] = numbers[i];
			}
		}
		numbers = update;
	}

	public double[] asArray()
	{
		double[] copy = new double[numbers.length];
		for (int i = 0; i < numbers.length; i++)
		{
			copy[i] = numbers[i];
		}
		return copy;
	}
}
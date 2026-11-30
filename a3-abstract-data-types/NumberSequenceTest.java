// NumberSequenceTest.java

/****************************************************************

NumberSequenceTest is a test program for the classes
ArrayNumberSequence and LinkedNumberSequence.

Author
Fadil Galjic

****************************************************************/

import static java.lang.System.out;

class NumberSequenceTest
{
    public static void main (String[] args)
    {
		double[] realNumbers =
		    {8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0};
        NumberSequence sequence = null;
        sequence = new ArrayNumberSequence(realNumbers);
        // sequence = new LinkedNumberSequence(realNumbers);
        out.println("the sequence:");
        out.println(sequence);
        out.println();

        int length = sequence.length();
        out.println("length: " + length);
        double upper = sequence.upperBound();
        double lower = sequence.lowerBound();
        out.println("one upper bound: " + upper);
        out.println("one lower bound: " + lower);
        out.println();

        out.println("number at position 3: " + sequence.numberAt(3));
        out.println("position of 8.0: " + sequence.positionOf(8.0));
        out.println();

        if (sequence.isIncreasing())
        {
            out.println("is increasing: true");
        }
        else
        {
            out.println("is increasing: false");
        }

        if (sequence.isDecreasing())
        {
            out.println("is decreasing: true");
        }
        else
        {
            out.println("is decreasing: false");
        }

        if (sequence.contains(16.0))
        {
            out.println("contains 16.0: true");
        }
        else
        {
            out.println("contains 16.0: false");
        }
        out.println();

        out.println("add 32.0:");
        sequence.add(32.0);
        out.println(sequence);
        out.println("insert 0.0 at position 7:");
        sequence.insert(7, 0.0);
        out.println(sequence);
        out.println("remove at position 7:");
        sequence.removeAt(7);
        out.println(sequence);
        out.println();

        double [] array = sequence.asArray();
        out.println("corresponding array:");
        for (int i = 0; i < array.length; i++)
        {
            out.print(array[i] + " ");
        }

        out.println();
    }
}
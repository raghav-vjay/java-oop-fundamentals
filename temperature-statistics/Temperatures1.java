// Temperatures1.java

// proccessing measurement data


/**********************************************************************

A problem: processing measurement data

Temperature measurements are taken in one and the same place for a couple
of weeks. The measurements are taken regularly � the same number of
measurements each week. At the end of the measurement period the collected
data is to be processed: for each week the least, the greatest and the
average temperature is to be determined. The least, greatest and
average temperature for the whole period is also to be computed.

A solution to the problem

This program reads the temperatures and displays them. Then the least,
greatest and average temperature for each week is computed and stored.
These results are printed on the standard output device. Finally, the
least, greatest and average temperature over the whole measurement
period is decided. These results are also printed on the standard
output device.

Author: Fadil Galjic

**********************************************************************/


import static java.lang.System.out; // Scanner, Locale
import java.util.*;

class Temperatures1
{
	public static void main (String[] args)
	{
 		out.println("TEMPERATURES\n");

		// input tool
		Scanner in = new Scanner(System.in);
		in.useLocale(Locale.US);

        // enter the number of weeks and measurements
		out.print("number of weeks: ");
		int nofWeeks = in.nextInt();
		out.print("number of measurements per week: ");
		int nofMeasurementsPerWeek = in.nextInt();

        // storage space for temperature data
        double[][] t = new double[nofWeeks + 1]
                                 [nofMeasurementsPerWeek + 1];

        // read the temperatures
		for (int week = 1; week <= nofWeeks; week++)
		{
			out.println("temperatures - week " + week + ":");
			for (int measurement = 1;
				measurement <= nofMeasurementsPerWeek; measurement++)
				t[week][measurement] = in.nextDouble();
		}
		out.println("");

		// show the temperatures
		out.println("the temperatures");
        for (int week = 1; week <= nofWeeks; week++)
        {
			for (int measurement = 1;
			    measurement <= nofMeasurementsPerWeek; measurement++)
			    out.print(t[week][measurement] + " ");
		    out.println("");
		}
		out.println("");

		// the least, greatest and average temperatures - weekly
		double[] minT = new double[nofWeeks + 1];
		double[] maxT = new double[nofWeeks + 1];
		double[] sumT = new double[nofWeeks + 1];
		double[] avgT = new double[nofWeeks + 1];
		// add code here

		// calcutating the min, min, sun and avg temperatures
		// begin by looping through the individual weeks
		for (int week = 1; week <= nofWeeks; week++)
		{
			// initializing the variables for each week with the first measurement
			 sumT[week] = minT[week] = maxT[week] = t[week][1];

			// looping through the individual measurements of each week from week 2
			for (int measurement = 2; measurement <= nofMeasurementsPerWeek; measurement++)
			{
				// calulating sum
				sumT[week] = sumT[week] + t[week][measurement];
				
				// updating min
				if (t[week][measurement] < minT[week]) 
				{
					minT[week] = t[week][measurement];
				}

				// updating max
				if (t[week][measurement] > maxT[week]) 
				{
					maxT[week] = t[week][measurement];
				}
			}
			avgT[week] = sumT[week] / nofMeasurementsPerWeek;
		}

		// show the least, greatest and average temperatures
		out.println("the least, greatest and average temperatures"
		    + " - weekly");
		for (int week = 1; week <= nofWeeks; week++)
			out.print(minT[week] + " ");
		out.println("");
		for (int week = 1; week <= nofWeeks; week++)
			out.print(maxT[week] + " ");
		out.println("");
		for (int week = 1; week <= nofWeeks; week++)
			out.print(avgT[week] + " ");
		out.println("");
		out.println();

		// the least, greatest and average temperatures - whole period
		double minTemp = minT[1];
		double maxTemp = maxT[1];
		double sumTemp = sumT[1];
		double avgTemp = 0;
		// add code here

		// initializing the varibale which will be used to calculate avg temperature
		double sumAvgTemp = avgT[1];

		// calculating the min, max and sum temperatures for the whole period
		// looping individual weeks starting from week 2 since the initial values are from week 1
		for (int week = 2; week <= nofWeeks; week++) 
		{
			// updating min
			if (minT[week] < minTemp) 
			{
				minTemp = minT[week];
			}

			// updating max
			if (maxT[week] > maxTemp) 
			{
				maxTemp = maxT[week];
			}

			// calculating sum
			sumTemp = sumTemp + sumT[week];

			// calculating sum of avg temperatures
			sumAvgTemp = sumAvgTemp + avgT[week];

		}

		avgTemp = sumAvgTemp / nofWeeks;

        // show the least, greatest and average temperature for
        // the whole period
		out.println("the least, greatest and average temperature"
		    + " - whole period");
        out.println(minTemp + "\n" + maxTemp + "\n" + avgTemp);

		// Extra addition of an extra line for a clear end of output
		out.println();
    }
}

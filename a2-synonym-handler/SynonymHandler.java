// SynonymHandler

/****************************************************************

SynonymHandler handles information about synonyms for various
words.

The synonym data can be read from a file and handled in various
ways. These data consists of several lines, where each line begins
with a word, and this word is followed with a number of synonyms.

The synonym line for a given word can be obtained. It is possible
to add a synonym line, and to remove the synonym line for a given
word. Also a synonym for a particular word can be added, or
removed. The synonym data can be sorted. Lastly, the data can be
written to a given file.

Author: Fadil Galjic

****************************************************************/

import java.io.*;    // FileReader, BufferedReader, PrintWriter,
                     // IOException

class SynonymHandler
{
	// readSynonymData reads the synonym data from a given file
	// and returns the data as an array
    public static String[] readSynonymData (String synonymFile)
                                         throws IOException
    {
        BufferedReader reader = new BufferedReader(
	        new FileReader(synonymFile));
        int numberOfLines = 0;
        String synonymLine = reader.readLine();
        while (synonymLine != null)
        {
			numberOfLines++;
			synonymLine = reader.readLine();
		}
		reader.close();

		String[] synonymData = new String[numberOfLines];
        reader = new BufferedReader(new FileReader(synonymFile));
		for (int i = 0; i < numberOfLines; i++)
		    synonymData[i] = reader.readLine();
		reader.close();

		return synonymData;
    }

    // writeSynonymData writes a given synonym data to a given
    // file
    public static void writeSynonymData (String[] synonymData,
        String synonymFile) throws IOException
    {
        PrintWriter writer = new PrintWriter(synonymFile);
        for (String synonymLine : synonymData)
            writer.println(synonymLine);
        writer.close();

    }

    // synonymLineIndex accepts synonym data, and returns the
    // index of the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
	private static int synonymLineIndex (String[] synonymData,
        String word) throws IllegalArgumentException
    {
		int delimiterIndex = 0;
		String w = "";
		int i = 0;
		boolean wordFound = false;
		while (!wordFound  &&  i < synonymData.length)
		{
		    delimiterIndex = synonymData[i].indexOf('|');
		    w = synonymData[i].substring(0, delimiterIndex).trim();
		    if (w.equalsIgnoreCase(word))
				wordFound = true;
			else
				i++;
	    }

	    if (!wordFound)
	        throw new IllegalArgumentException(
		        word + " not present");

	    return i;
	}

    // getSynonymLine accepts synonym data, and returns
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
    public static String getSynonymLine (String[] synonymData,
        String word) throws IllegalArgumentException
    {
		int index = synonymLineIndex(synonymData, word);
	    return synonymData[index];
	}

    // addSynonymLine accepts synonym data, and adds a given
    // synonym line to the data.
	public static String[] addSynonymLine (String[] synonymData,
	    String synonymLine)
	{
		String[] newData = new String[synonymData.length + 1];
		for (int i = 0; i < synonymData.length; i++)
		    newData[i] = synonymData[i];
		newData[newData.length - 1] = synonymLine;

	    return newData;
	}

    // removeSynonymLine accepts synonym data, and removes
    // the synonym line corresponding to a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
	public static String[] removeSynonymLine (String[] synonymData,
	    String word) throws IllegalArgumentException
	{
		int removeLineIndex = synonymLineIndex(synonymData, word); // the synonym line index method will throw the exception for u
        String[] rtnData = new String[synonymData.length - 1];
        int j = 0; // for counting throught the index of rtnData
        for (int i = 0; i < synonymData.length; i++) {
            if (i != removeLineIndex) {
                rtnData[j] = synonymData[i];
                j++; 
            }
        }
        return rtnData;
    }

    // getSynonyms returns synonyms in a given synonym line.
	private static String[] getSynonyms (String synonymLine)
	{
        String [] split = synonymLine.split(" \\| "); // \\| is used to tell java to interpret | as a character
        String synonyms = split[1]; // contains only the synonyms
        String[] synonymArray = synonyms.split(", " ); // splits the synonyms into an array
        return synonymArray;
	}

    // addSynonym accepts synonym data, and adds a given
    // synonym for a given word.
    // If the given word is not present, an exception of
    // the type IllegalArgumentException is thrown.
	public static void addSynonym (String[] synonymData,
	    String word, String synonym) throws IllegalArgumentException
	{
        int index = synonymLineIndex(synonymData, word);
        synonymData[index] = synonymData[index] + ", " + synonym;
	}

    // removeSynonym accepts synonym data, and removes a given
    // synonym for a given word.
    // If the given word or the given synonym is not present, an
    // exception of the type IllegalArgumentException is thrown.
    // If there is only one synonym for the given word, an
    // exception of the type IllegalStateException is thrown.
	public static void removeSynonym (String[] synonymData,
	    String word, String synonym)
	    throws IllegalArgumentException, IllegalStateException
	{
        int lineIndex = synonymLineIndex(synonymData, word); // throws IllegalArgumentException
        String[] synonyms = getSynonyms(synonymData[lineIndex]);
        if (synonyms.length <= 1) 
        {
            throw new IllegalStateException("There is only one synonym for this word: " + word);
        }
        int synonymIndex = -1; // Either we get the index or it remains -1 if the synonym is not present
        for (int i = 0; i < synonyms.length; i++)
        {
            if (synonym.equalsIgnoreCase(synonyms[i]))
            {
                synonymIndex = i;
            }
        }
        if (synonymIndex == -1) 
        {
            throw new IllegalArgumentException(word + " does not have the synonym: " + synonym);
        }
        String newLine = "";
        for (int i = 0; i < synonyms.length; i++)
        {
            if (i != synonymIndex)
            {
                if (newLine.equalsIgnoreCase(""))
                {
                    newLine = synonyms[i];
                }
                else
                {
                    newLine = newLine + ", " + synonyms[i];
                }
            }
        }
        synonymData[lineIndex] = word + " | " + newLine;
	}

    // sortIgnoreCase sorts an array of strings, using
    // the selection sort algorithm
    private static void sortIgnoreCase (String[] strings)
    {
        for (int i = 0; i < strings.length; i++)
        {
            int minIndex = i; // Assume that the smallest value is the first one in the unsorted part of the array
            for (int j = i + 1; j < strings.length; j++) // j only goes through the unsorted part of the array
            {
                if (strings[j].compareToIgnoreCase(strings[minIndex]) < 0) // if string j should be behind the current minimum
                {
                    minIndex = j; // update the minimum index to find the "smallest value" 
                }
            }
            String temp = strings[i];
            strings[i] = strings[minIndex];
            strings[minIndex] = temp;

        }
	}

    // sortSynonymLine accepts a synonym line, and sorts
    // the synonyms in this line
    private static String sortSynonymLine (String synonymLine)
    {
	    String[] synonyms = getSynonyms(synonymLine);
        sortIgnoreCase(synonyms);
        String newLine = "";
        for (int i = 0; i < synonyms.length; i++)
        {
            if (newLine.equalsIgnoreCase(""))
            {
                newLine = synonyms[i];
            }
            else
            {
                newLine = newLine + ", " + synonyms[i];
            }
        }
        int wordEndIndex = synonymLine.indexOf("|") - 1;
        String word = synonymLine.substring(0, wordEndIndex);
        String rtn = word + " | " + newLine;
        return rtn;
	}

    // sortSynonymData accepts synonym data, and sorts its
    // synonym lines and the synonyms in these lines
	public static void sortSynonymData (String[] synonymData)
	{
        sortIgnoreCase(synonymData);
        for (int i = 0; i < synonymData.length; i++)
        {
            synonymData[i] = sortSynonymLine(synonymData[i]);
        }
	}
}
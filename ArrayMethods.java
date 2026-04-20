import java.util.Arrays;

/**
 * ArrayMethods encapsulates an integer array and provides utility methods
 * for counting, summing, averaging, searching, copying, and reversing.
 *
 * @author Kamil Ahsan 
 * @version 1.0
 * @since 4/202/2026
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Returns the number of elements stored in myArray 
     */
    public int count()
    {
        int count = 0;
        for (int value : myArray)
        {
            count++;
        }
        return count;
    }

    public int sum()
    {
        int total = 0;
        for (int value : myArray)
        {
            total += value;
        }
        return total;
    }

    /**
     * Returns the arithmetic mean of all elements in myArray as a double.
     */
    public double average()
    {
        return (double) sum() / count();
    }

    /**
     * Returns the largest integer value contained in myArray.
     */
    public int findMax()
    {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > max)
            {
                max = myArray[i];
            }
        }
        return max;
    }

    /**
     * Returns the zero-based index of the largest integer in myArray.
     */
    public int findIndexOfMax()
    {
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > myArray[maxIndex])
            {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * Prints an int array to standard output in brace-enclosed, comma-separated format
     */
    public void print(int[] inArray)
    {
        System.out.print("{");
        for (int i = 0; i < inArray.length - 1; i++)
        {
            System.out.print(inArray[i] + ", ");
        }
        if (inArray.length > 0)
        {
            System.out.print(inArray[inArray.length - 1]);
        }
        System.out.println("}");
    }

    /**
     * Simple getter that returns a direct reference to myArray.
     */
    public int[] getArray()
    {
        return myArray;
    }

    /**
     * Creates and returns an independent copy of myArray using Arrays.copyOf().
     */
    public int[] copyArray()
    {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Searches myArray right to left and returns the last index of key
     */
    public int findLast(int key)
    {
        for (int i = myArray.length - 1; i >= 0; i--)
        {
            if (myArray[i] == key)
            {
                return i;
            }
        }
        return -1;
    }

    /**
     * Finds every index where key appears and returns them in a new array.
     */
    public int[] findAll(int key)
    {
        int occurrences = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                occurrences++;
            }
        }

        int[] result = new int[occurrences];

        int slot = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                result[slot] = i;
                slot++;
            }
        }

        return result;
    }

    /**
     * Reverses the order of inArray and returns the reversed result
     */
    public int[] reverseArray(int[] inArray)
    {
        int[] newArray = new int[inArray.length];
        for (int i = 0; i < inArray.length; i++)
        {
            newArray[i] = inArray[inArray.length - 1 - i];
        }
        inArray = newArray;
        return inArray;
    }
}
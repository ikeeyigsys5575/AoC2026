import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DayOne {
    private static ArrayList<Integer> inputNumbers = new ArrayList<>();

    public static void findID() {

    readLines("dayOneKeysInput.txt");
//    System.out.println(inputNumbers.size());

    Set<Integer> uniqueNumbersSet = new HashSet<>(inputNumbers);
    ArrayList<Integer> uniqueNumbers = new ArrayList<>(uniqueNumbersSet);

//    System.out.println(uniqueNumbers.size());

    ArrayList<Integer> uniqueNumbersCount = new ArrayList<>();

    for(int i = 0; i < uniqueNumbers.size(); i++) {
        uniqueNumbersCount.add(0);
            for(int number : inputNumbers) {
                if(number == uniqueNumbers.get(i)) {
                    uniqueNumbersCount.set(i, uniqueNumbersCount.get(i) + 1);
                }
            }
        }


//    System.out.println(uniqueNumbersCount.get(getLargestIndex(uniqueNumbersCount)) + " occurrences of " + uniqueNumbers.get(getLargestIndex(uniqueNumbersCount)));


    int index_one = getLargestIndex(uniqueNumbersCount);
    int id_one = uniqueNumbers.get(index_one);

    uniqueNumbersCount.remove(index_one);
    uniqueNumbers.remove(index_one);

    int index_two = getLargestIndex(uniqueNumbersCount);
    int id_two = uniqueNumbers.get(index_two);

    uniqueNumbersCount.remove(index_two);
    uniqueNumbers.remove(index_two);

    int index_three = getLargestIndex(uniqueNumbersCount);
    int id_three = uniqueNumbers.get(index_three);

    System.out.println("Answer one: " + (id_one * id_two * id_three));

    int smallIndexOne = getSmallestIndex(uniqueNumbersCount);
    int smallIdOne = uniqueNumbers.get(smallIndexOne);

    System.out.println(smallIdOne);

//    System.out.println("The least occurring ID appears " + uniqueNumbersCount.get(smallIndexOne));

    uniqueNumbersCount.remove(smallIndexOne);
    uniqueNumbers.remove(smallIndexOne);

    int smallIndexTwo = getSmallestIndex(uniqueNumbersCount);
    int smallIdTwo = uniqueNumbers.get(smallIndexTwo);

    uniqueNumbersCount.remove(smallIndexTwo);
    uniqueNumbers.remove(smallIndexTwo);

    int smallIndexThree = getSmallestIndex(uniqueNumbersCount);
    int smallIdThree = uniqueNumbers.get(smallIndexThree);

    System.out.println("Answer two: " + (smallIdOne * smallIdTwo * smallIdThree));
    }


    public static int getLargestIndex(ArrayList<Integer> integerArray) {
        int currentLargest = 0;
        int currentLargestIndex = 0;
        for(int i = 0; i < integerArray.size(); i++) {
            if(integerArray.get(i) > currentLargest) {
                currentLargest = integerArray.get(i);
                currentLargestIndex = i;
            }
        }

        return currentLargestIndex;
    }

    public static int getSmallestIndex(ArrayList<Integer> integerArray) {
        int currentLeast = integerArray.get(0);
        int currentLeastIndex = 0;
        for(int i = 0; i < integerArray.size(); i++) {
            if(integerArray.get(i) < currentLeast) {
                currentLeast = integerArray.get(i);
                currentLeastIndex = i;
            }
        }

        return currentLeastIndex;
    }


    public static void readLines(String fileName) {
        String line = null;
        try {
            File file = new File(fileName);
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while ((line = bufferedReader.readLine()) != null) {
                inputNumbers.add(stringToInt(line));
            }
            bufferedReader.close();
            fileReader.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public static Integer stringToInt(String input) {
        if(isInteger(input)) {
            return Integer.valueOf(input);
        } else  {
            return 0;
        }
    }

public static Boolean isInteger(String input) {
    try {
        Integer newInt = Integer.valueOf(input);
    } catch (Exception e) {
        return false;
    }
    return true;
}


}

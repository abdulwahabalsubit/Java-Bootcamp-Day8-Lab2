//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);

/*
1.Write a program to find all of the longest word in a given dictionary.
Example:
{ "cat", "dog", "red", "is", "am" } Expected
Output:
"cat", "dog", "red"
 */
    System.out.println("find all of the longest word");
    String words[] = {"cat", "dog", "red", "is", "am"};
    int wordLength = 0;
    ArrayList<String> longestWords = new ArrayList<>();

    for (int i = 0; i < words.length; i++) {
        if (words[i].length() >= wordLength)
            wordLength = words[i].length();
    }
    for (int i = 0; i < words.length; i++) {
        if (words[i].length() == wordLength)
            longestWords.add(words[i]);
    }

    System.out.println(longestWords);

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
2. Write a program that displays the number of occurrences of an element in the array.
Original Array: [1,1,1,3,3,5]
Sample Output:
3 occurs 2 times
1 occurs 3 times
9 occurs 0 time
*/
    System.out.println("How many occurrence number ");
    int[] occurrenceNumber = {1, 1, 1, 3, 3, 5};
    int occuCount;
    int occuNumber;
    for (int j = 0; j < 3; j++) {
        System.out.print("enter number to find how many occurrence: ");
        occuNumber = input.nextInt();
        occuCount = 0;
        for (int i = 0; i < occurrenceNumber.length; i++) {
            if (occuNumber == occurrenceNumber[i]) {
                occuCount++;
            }
        }
        System.out.println(occuNumber + " occurs " + occuCount + " times");
    }


    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
3.Write a program to find the k largest elements in a given array.
Elements in the array can be in any order.
Original Array: [1, 4, 17, 7, 25, 3, 100]
Expected Output: 3
largest elements of the said array are: 100 25 17
 */

    System.out.print("find the k largest elements in a given: ");
    int kLargest = input.nextInt();
    int arrayLargest[] = {1, 4, 17, 7, 25, 3, 100};
    int largestNumber[] = new int[kLargest];
    int largNumber = arrayLargest[0];
    int largNumberIndex = 0;
    ArrayList<Integer> largestElements = new ArrayList<>();

    for (int k = 0; k < largestNumber.length; k++) {
        for (int i = 0; i < arrayLargest.length; i++) {
            if (arrayLargest[i] > largNumber) {
                largNumber = arrayLargest[i];
                largNumberIndex = i;
            }
        }
        largestNumber[k] = largNumber;
        arrayLargest[largNumberIndex] = 0;
        largNumber = 0;
    }

    System.out.println(kLargest + " largest elements of the said array are: ");
    for (int largNum = 0; largNum < largestNumber.length; largNum++) {
        System.out.print(largestNumber[largNum] + " ");
    }

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
4. Create a method to reverse an array of integers. Implement the method without creating a new array.
Original Array: [5,4,3,2,1]
Expected Output:
Reversed Array:  1 2 3 4 5
*/

    System.out.println("Reverse an array");
    int unreverseArray[] = {5, 4, 3, 2, 1};
    for (int i = 0; i < unreverseArray.length / 2; i++) {
        int temp = unreverseArray[i];
        unreverseArray[i] = unreverseArray[unreverseArray.length - 1 - i];
        unreverseArray[unreverseArray.length - 1 - i] = temp;
    }

    for (int i = 0; i < unreverseArray.length; i++) {
        System.out.print(unreverseArray[i] + " ");
    }

    System.out.println();
    System.out.println("======================================");
    System.out.println();

 /*
    5. Write a menu driven Java program with following option:
    1. Accept elements of an array
    2. Display elements of an array
    3. Search the element within array
    4. Sort the array
    5. To Stop the size of the array should be entered by the user.
 */

    int selection;

    ArrayList<Integer> elements = new ArrayList<>();

    do {
        System.out.println("=====Select from our menu=====\n1. Accept elements of an array\n" +
                "2. Display elements of an array\n" +
                "3. Search the element within array\n" +
                "4. Sort the array\n" +
                "5. To Stop the size of the array should be entered by the user.");


        System.out.println("-----------------------------------------");
        System.out.print("*** enter your selection: *** ");
        selection = input.nextInt();
        switch (selection) {
            case 1:
                input.nextLine();
                System.out.print("Enter your element in the list: ");
                elements.add(input.nextInt());
                break;
            case 2:
                if (!elements.isEmpty()) {
                    System.out.println("Display elements of an array");
                    for (Integer element : elements)
                        System.out.print(element + " ");
                } else
                    System.err.println("Your list is empty!!");
                System.out.println();
                break;
            case 3:
                input.nextLine();
                System.out.print("enter your text: ");
                Integer searchElement = input.nextInt();
                for (Integer element : elements) {
                    if (element == searchElement) {
                        System.out.println();
                        System.out.println("#######");
                        System.out.println("the string is exist: " + searchElement);
                        System.out.println("#######");
                        break;
                    } else {
                        System.out.println();
                        System.out.println("#######");
                        System.out.println("the string is not exist: " + searchElement);
                        System.out.println("#######");
                        System.out.println();
                        break;
                    }
                }
                break;
            case 4:
                int arrLenght = elements.size();
                for (int i = 0; i < arrLenght - 1; i++) {
                    for (int j = 0; j < arrLenght - i - 1; j++) {
                        if (elements.get(j) > elements.get(j + 1)) {
                            int temp = elements.get(j);
                            elements.set(j, elements.get(j + 1));
                            elements.set(j + 1, temp);
                        }
                    }
                }
                break;
            case 5:
                System.out.println("thanks for your time bye :)");
                break;
            default:
                System.out.println("pleas select the correct number from our menu");
                System.out.println();
        }
    }
    while (selection != 5);

    System.out.println();
    System.out.println("======================================");
    System.out.println();

 /*
6. Create a method that generates a random number within a given range.
Allow the user to specify the range and call the method to display random numbers.
Hint: use Random class
Sample Output:
Enter the minimum value of the range: 10
Enter the maximum value of the range: 100
Enter the number of random numbers to generate: 5
Random numbers within the specified range:
71 - 98 - 96 - 71 - 71
 */
    ArrayList<Integer> listOfRandomNumber = new ArrayList<>();
    System.out.print("Enter the minimum value of the range: ");
    int min = input.nextInt();
    System.out.print("Enter the maximum value of the range: ");
    int max = input.nextInt();
    System.out.print("Enter the number of random numbers to generate: ");
    int randomCount = input.nextInt();
    listOfRandomNumber = generateNumber(min, max, randomCount);

    System.out.println("Random numbers within the specified range:\n" + listOfRandomNumber);

    System.out.println();
    System.out.println("======================================");
    System.out.println();
/*
7. Write a program that checks the strength of a password.
Create a method that evaluates a password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.  - - -
We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase,
each of which assigns a score based on specific criteria.
The totalScore is calculated by adding the scores from these methods.
Classify the password as strong (8 or more), moderately strong (5 or more), or weak based on the totalScore.
- The criteria for scoring:
• Length:
0-5 characters (0 points),
6-7 characters (2 points),
8 or more characters (3 points).
• Special characters:
Absence (0 points),
Presence (2 points).
• Uppercase and lowercase letters:
Absence of both (0 points),
presence of both (3 points).
Example:
Enter a password: 3456
Expected Output: Password is weak.
 */
    System.out.print("enter your password: ");
    String password = input.nextLine();
    int totalScores = 0;
    totalScores += checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
    if (totalScores >= 8)
        System.out.println("Password is strong.");
    else if (totalScores < 8 && totalScores >= 5)
        System.out.println("Password is moderately strong.");
    else
        System.out.println("Password is weak.");

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
and each subsequent number in the sequence is the sum of the two preceding ones.
Example:
Enter the number of Fibonacci terms to generate: 10
Expected Output:
Fibonacci sequence with 10 terms:
0 1 1 2 3 5 8 13 21 34
     */
    System.out.print("Enter the number of Fibonacci terms to generate:");
    int limit = input.nextInt();
    System.out.println("Fibonacci sequence with " + limit + " terms:");
    printFibonacci(limit);
}

public ArrayList<Integer> generateNumber(int start, int bound, int count) {
    ArrayList<Integer> randomNumber = new ArrayList<>();
    Random random = new Random();
    for (int i = 0; i <= count; i++) {
        randomNumber.add(random.nextInt(start, bound + 1));
    }
    return randomNumber;
}

public int checkLength(String password) {
    int result = 0;
    if (password.length() <= 5)
        result = 0;
    else if (password.length() >= 6 && password.length() <= 7)
        result = 2;
    else if (password.length() >= 8)
        result = 3;
    return result;
}

public int checkSpecialCharacters(String password) {
    int result = 0;
    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
            result = 2;
        }
    }

    return result;
}

public int checkUpperCaseLowerCase(String password) {
    int result = 0;
    boolean upperCase = false;
    boolean lowerCase = false;
    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (Character.isUpperCase(c))
            upperCase = true;

        if (Character.isLowerCase(c))
            lowerCase = true;
    }
    if (lowerCase && upperCase)
        result = 3;
    else
        result = 0;
    return result;
}

public static void printFibonacci(int limit) {
    long firstNum = 0, secondNum = 1;

    for (int i = 0; i < limit; i++) {
        System.out.print(firstNum + " ");
        long nextNum = firstNum + secondNum;
        firstNum = secondNum;
        secondNum = nextNum;
    }
}
/**********************************************************************************************
 * @file : Dlewor.java
 * @description : A totally original word game that selects a five-letter word from a dictionary
 *                file and allows the user six turns to guess the target word. Color-coding the
 *                letters with grey (not in the target word), yellow (in the target word, but
 *                incorrectly placed), or green (in the target word and in the correct place)
 *                provides the user with "hints" in order to guess the word.
 * @author : Ella Shipman
 * @date : 14 February 2025
 *********************************************************************************************/

import java.util.*;
import java.io.*;

public class Dlewor {

    //Constants to allow colored text and backgrounds
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m";
    public static final String ANSI_GREEN_BACKGROUND = "\u001B[42m";
    public static final String ANSI_YELLOW_BACKGROUND = "\u001B[43m";
    public static final String ANSI_WHITE_BACKGROUND = "\u001B[47m";


    /*  --------------------------------------------------------------------------------------
     *   Main method
     */
    public static void main(String[] args) {
        //Print welcome message
        System.out.println("Welcome to Dlewor(TM)");

        //List of available words
        ArrayList<String> masterDictionary;
        masterDictionary = sortDictionary(args[0]);
        Collections.sort(masterDictionary);

        ArrayList<String> testDictionary;
        testDictionary = sortDictionary(args[0]);
        Collections.sort(testDictionary);
        System.out.println(testDictionary);

        //Establishing alphabet for printing
        int[] alphabetList = createAlphabet();
        int[] alphabetStatus = new int[alphabetList.length];
        for (int i = 0; i < alphabetStatus.length; i++) {
            alphabetStatus[i] = -1;
        }

        //Choosing the target word
        String winningWord = chooseWord(masterDictionary);

        //Setting up game
        int TURNS = 0;
        Scanner wordReader = new Scanner(System.in);
        String userWord = null;

        //While turns remain, prompt for user input
        while (TURNS < 7) {
            System.out.print("Enter word (" + TURNS + "): ");

            userWord = wordReader.nextLine();
            userWord = userWord.toLowerCase(Locale.ROOT);

            //If valid then print out with color-coding, if invalid prompt again
            if (isSorted(masterDictionary, testDictionary)) {
                if (binarySearch(userWord, 0, (masterDictionary.size() - 1), masterDictionary) > -1) {
                    matchDlewor(userWord, winningWord, alphabetList, alphabetStatus);
                    TURNS++;
                } else {
                    System.out.println("Invalid word.");
                }
            } else if (linearSearch(userWord, (masterDictionary.size() - 1), masterDictionary) > -1) {
                matchDlewor(userWord, winningWord, alphabetList, alphabetStatus);
                TURNS++;
            } else {
                System.out.println("Invalid word.");
            }
        }
        //Print losing message
        System.out.println("GAME OVER!");
        System.out.println("The correct word was \"" + winningWord + "\".");
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   sortDictionary - sorts imported dictionary file and creates an ArrayList of all
     *                    words that are five letters in length. Returns the list of words.
     *   dictionary : the chosen dictionary file.
     */
    public static ArrayList<String> sortDictionary(String dictionary) {
        ArrayList<String> wordList = new ArrayList<>();
        FileInputStream currentDictionary = null;

        //Checking for null dictionary
        try {
            currentDictionary = new FileInputStream(dictionary);
        } catch (FileNotFoundException e) {
            System.out.println("Dictionary not found!");
            System.exit(1);
        }

        Scanner dictionaryReader = new Scanner(currentDictionary);

        //If word has five letters, add to list
        while (dictionaryReader.hasNextLine()) {
            String currentWord = dictionaryReader.nextLine();

            if (currentWord.length() == 5) {
                wordList.add(currentWord);
            }
        }

        //Return list
        return wordList;
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   chooseWord - Generates a random number and selects the winning word out of the
     *                masterDictionary. Returns the selected word.
     *   dictionary : the sorted dictionary of five-letter words.
     */
    public static String chooseWord(ArrayList<String> dictionary) {
        Random randomGenerator = new Random();
        int randNum = randomGenerator.nextInt(dictionary.size());

        String chosenWord = null;
        try {
            chosenWord = dictionary.get(randNum);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Unable to select a target word.");
            System.exit(1);
        }

        return chosenWord;
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   isSorted - Compares two lists against each other and determines if they match.
     *              Returns a boolean.
     *   dictionary : the sorted dictionary of five-letter words.
     */
    public static boolean isSorted(ArrayList<String> mainDict, ArrayList<String> comparedDict) {
        return comparedDict.equals(mainDict);
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   linearSearch - Linearly searches through an ArrayList of words to find a given
     *                  word. Returns the index of the target word in the dictionary, otherwise
     *                  returns -1.
     *   target : the word to be matched.
     *   start_index : the starting index for the dictionary.
     *   end_index : the ending index for the dictionary.
     *   dictionary : the dictionary of five-letter words.
     */
    public static int linearSearch(String target, int index, ArrayList<String> dictionary) {
        if (index < 0) {
            return -1;
        }
        if (dictionary.get(index).equals(target)) {
            return index;
        } else {
            return linearSearch(target, index - 1, dictionary);
        }
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   binarySearch - Searches through a list for a target word by splitting the list into
     *                  parts. Returns the index of the target word in the list.
     *   target : the word to be matched.
     *   start_index : the starting index for the dictionary.
     *   end_index : the ending index for the dictionary.
     *   dictionary : the sorted dictionary of five-letter words.
     */
    public static int binarySearch(String target, int start_index, int end_index, ArrayList<String> dictionary) {
        if (start_index <= end_index) {
            int index = (start_index + ((end_index -1) / 2));

            //If index exceeds the end_index, go from and start_index linearly
            if (index > end_index) {
                index = start_index;
            }

            if (target.compareTo(dictionary.get(index)) == 0) {         //Match
                return index;
            } else if (target.compareTo(dictionary.get(index)) < 0) {       //Left of list
                return binarySearch(target, start_index, (index -1), dictionary);
            } else {                                                        //Right of list
                return binarySearch(target, (index+1), end_index, dictionary);
            }
        }
        return -1;
    }
    //  --------------------------------------------------------------------------------------

    /*  --------------------------------------------------------------------------------------
     *   matchDlewor - Compares a user-inputted word to the winning word of the game. Prints
     *                  out the user's word with color-coded letters.
     *   goalWord : the word to be matched.
     *   userWord : the word inputted by the user
     *   alphabet : the game's alphabet.
     *   alphabetStatus : the color-coding of the alphabet.
     */
    public static void matchDlewor(String userWord, String goalWord, int[] alphabet, int[] alphabetStatus){
        int target_size = goalWord.length();

        //Separate each string into a char array
        char[] userLetters = new char[target_size];
        char[] goalLetters = new char[target_size];

        for (int i = 0; i < target_size; i++) {
            userLetters[i] = userWord.charAt(i);
            goalLetters[i] = goalWord.charAt(i);
        }

        //Tracking matches between userWord and goalWord
        int[] userMatch = new int[target_size];             //0 = no match, 1 = wrong spot, 2 = correct spot
        int[] goalMatch = new int[target_size];             //0 = no match, 1 = match

        //Check for correct letters in correct places
        for (int i = 0; i < target_size; i++) {
            if (goalLetters[i] == userLetters[i]) {
                userMatch[i] = 2;
                goalMatch[i] = 1;
            }
        }

        //Checking for a complete match
        if (foundMatch(userMatch)) {
            printDlewor(userWord, userMatch, null);
            System.out.println();
            System.out.println("CORRECT!");
            System.exit(0);
        }

        //Check for correct letters in incorrect places
        for (int i = 0; i < target_size; i++) {
            if (userMatch[i] == 0) { //Char in userWord is open
                for (int j = 0; j < target_size; j++) {
                    if ((userLetters[i] == goalLetters[j]) && (userMatch[i] == 0)) {    //Chars match and place in userWord is open
                        if (goalMatch[j] == 0) {                                        //Place in goalWord is open
                            userMatch[i] = 1;
                            goalMatch[j] = 1;
                            break;
                        }
                    }
                }
            }
        }

        //Print out words
        printDlewor(userWord, userMatch, null);
        updateAlphabet(alphabet, alphabetStatus, userWord, userMatch);
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   foundMatch - Compares integers in an array to check if all elements are the same.
     *                Returns a boolean, true for match and false otherwise.
     *   charStatus : an integer array with the match status of each character in a word.
     */
    public static boolean foundMatch(int[] charStatus) {
        for (int i = 0; i < charStatus.length; i++) {
            if (charStatus[i] != 2) {                       //All chars must = 2 to match
                return false;
            }
        }

        return true;
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   printDlewor - Prints out any String with color-coded [grey, yellow, green] chars
     *                 based on an integer value [0, 1, 2].
     *   givenStr : any string.
     *   charColor : an array detailing the match status of the given string.
     *   letters : the game's alphabet.
     */
    public static void printDlewor(String givenStr, int[] charColor, int[] letters) {
        if (givenStr != null) {                                                                     //Printing one word
            for (int i = 0; i < charColor.length; i++) {
                if (charColor[i] == 2) {
                    System.out.print(ANSI_GREEN_BACKGROUND + ANSI_BLACK + "" + givenStr.charAt(i));
                    System.out.print(ANSI_RESET);
                } else if (charColor[i] == 1) {
                    System.out.print(ANSI_YELLOW_BACKGROUND + ANSI_BLACK + "" + givenStr.charAt(i));
                    System.out.print(ANSI_RESET);
                } else {
                    System.out.print(ANSI_WHITE_BACKGROUND + ANSI_BLACK + "" + givenStr.charAt(i));
                    System.out.print(ANSI_RESET);
                }
            }
        } else {                                                                                    //Printing alphabet
            System.out.print("                                                                 Your alphabet: ");
            for (int i = 0; i < charColor.length; i++) {
                if (charColor[i] == 2) {
                    System.out.print(ANSI_GREEN_BACKGROUND + ANSI_BLACK + "" + (char) letters[i]);
                    System.out.print(ANSI_RESET);
                } else if (charColor[i] == 1) {
                    System.out.print(ANSI_YELLOW_BACKGROUND + ANSI_BLACK + "" + (char) letters[i]);
                    System.out.print(ANSI_RESET);
                } else if (charColor[i] == -1){
                    System.out.print(ANSI_BLACK_BACKGROUND + ANSI_WHITE + "" + (char) letters[i]);
                    System.out.print(ANSI_RESET);
                } else {
                    System.out.print(ANSI_WHITE_BACKGROUND + ANSI_BLACK + "" + (char) letters[i]);
                    System.out.print(ANSI_RESET);
                }
            }
            System.out.println();
        }
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   createAlphabet - Creates a 33-character alphabet for the game.
     */
    public static int[] createAlphabet() {
        //Making the alphabet list
        int[] alphabet = new int[33];
        for (int i = 97; i <= 122; i++) {
            alphabet[i - 97] = i;
        }

        //Adding special characters
        alphabet[26] = 225;
        alphabet[27] = 233;
        alphabet[28] = 237;
        alphabet[29] = 243;
        alphabet[30] = 246;
        alphabet[31] = 250;
        alphabet[32] = 252;

        System.out.print("Your alphabet: ");
        for (int i = 0; i < alphabet.length; i++) {
            System.out.print((char) alphabet[i]);
        }
        System.out.println();

        return alphabet;
    }
    //  --------------------------------------------------------------------------------------


    /*  --------------------------------------------------------------------------------------
     *   updateAlphabet - Assigns the alphabet a number based on the user's input [black, grey,
     *                    yellow, green == -1, 0, 1, 2].
     *   letters : the game's alphabet.
     *   letterStatus : the color-coding based on previous guesses.
     *   word : the user's word.
     *   charColor : the color-coding of the user's word.
     */
    public static void updateAlphabet(int[] letters, int[] letterStatus, String word, int[] charColor) {

        for (int i = 0; i <= word.length() - 1; i++) {
            for (int j = 0; j <= letters.length - 1; j++) {
                if (word.charAt(i) == letters[j]) {
                    letterStatus[j] = charColor[i];
                }
            }
        }

        printDlewor(null, letterStatus, letters);
    }
    //  --------------------------------------------------------------------------------------
}

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class AnagramSolver {
    private HashMap<String, LetterInventory> wordInventory;
    private ArrayList<String> smallerDict;
    private ArrayList<String> currentList;
    private List<List<String>> resultList;
    /*
     * pre: dictionary != null
     * @param dictionary Contains the words to form anagrams from.
     */
    public AnagramSolver(Set<String> dictionary) {
        // check preconditions
        if(dictionary == null) {
            throw new IllegalArgumentException("Dictionary cannot be null.");
        }
        wordInventory = new HashMap<>();
        for(String word: dictionary) {
           wordInventory.putIfAbsent(word, new LetterInventory(word));
        }
    }

    /*
     * pre: maxWords >= 0, s != null, s contains at least one 
     * English letter.
     * Return a list of anagrams that can be formed from s with
     * no more than maxWords, unless maxWords is 0 in which case
     * there is no limit on the number of words in the anagram
     */
    public List<List<String>> getAnagrams(String s, int maxWords) {
        if (!checkPreconditions(s, maxWords)) {
            throw new IllegalArgumentException();
        }
        // lot of pre-processing, make s inv, instantialize, then sorting
        LetterInventory sInv = new LetterInventory(s);
        this.resultList = new ArrayList<>();
        this.currentList = new ArrayList<>();
        this.smallerDict = getSmallDict(sInv);
        Collections.sort(smallerDict);
        getAnagramsHelper(sInv, 0, maxWords);
        Collections.sort(resultList, new AnagramComparator());
        return resultList;
    }

    /**
     * The actual anagrams list.
     * @param sInv
     * @param index
     */
    private void getAnagramsHelper(LetterInventory sInv, int index, int max) {
        // base case, we found a perfect match
        if(sInv.isEmpty()) {
            resultList.add(new ArrayList<>(currentList));
        }
        // process recursion, if we are not at the maxWords yet, keep going
        if(!(currentList.size() == max && max > 0)) {
            for(int current = index; current < smallerDict.size(); current++) {
                String word = smallerDict.get(current);
                LetterInventory wordInv = wordInventory.get(word);
                LetterInventory diff = sInv.subtract(wordInv);
                //still a possible anagram, let's actually recurse
                // but if it is null, just don't consider it (hence if statement)
                if(diff != null) {
                    currentList.add(word);
                    // considered possibility, keep on going with the new LetterInvetory + next word
                    getAnagramsHelper(diff, current, max);
                    // remove to look at other possibilities, if it worked then it'll be in result
                    currentList.remove(currentList.size() - 1);
                }
            }
        }
    }
    
    /**
     * Check the precondition for anagrams. 
     * pre: maxWords >= 0, s != null, s contains at least one english letter.
     * @param s
     * @param maxWords
     * @return true/false/illegalargument error if needs aren't met
     */
    private boolean checkPreconditions(String s, int maxWords) {
        if(s == null) {
            throw new IllegalArgumentException("Must be a word");
        } else if (maxWords < 0) {
            throw new IllegalArgumentException("Max words must be 0 or greater.");
        }
        // valid letter?
        for(int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if(Character.isLetter(current)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get a smaller dictionary of words to choose from.
     * @param sInventory
     * @return a smaller dictionary of words, use in the recursive step of our program
     */
    private ArrayList<String> getSmallDict(LetterInventory sInventory) {
        ArrayList<String> smallDict = new ArrayList<String>();
        for(String s : wordInventory.keySet()) {
            LetterInventory current = wordInventory.get(s);
            // we found words that are candidates
            if(sInventory.subtract(current) != null){
                smallDict.add(s);
            }
        }
        return smallDict;
    }
    
    /**
     * Based on the given comparator snippet in Mike's assignment specs. Compare
     * two lists of strings to sort our anagrams.
     */
    private static class AnagramComparator implements Comparator<List<String>> {
        public int compare(List<String> a, List<String> b) {
            // check if sizes are equal
            if(a.size() != b.size()) {
                int aSize = a.size();
                int bSize = b.size();
                return Integer.compare(aSize, bSize);
            }
            // check which anagram list should go first
            for(int i = 0; i < a.size(); i++) {
                int result = a.get(i).compareTo(b.get(i));
                if(result != 0) {
                    return result;
                }
            }
            return 0;
        }
    } 
} 
    




public class LetterInventory {
    private static final int NUM_ALPHA = 26;
    private static final char START_ALPHA = 'a';
    private int total;
    private int[] letterCount;
    private String word;
    
    /**
     * Constructor for a letter inventory object. Linked the java documentation for the String
     * class for the ReplaceAll method that I used in this constructor.
     * https://docs.oracle.com/javase/8/docs/api/java/lang/String.html#replaceAll-java.lang.
     * String-java.lang.String-
     * @param word
     */
    public LetterInventory (String word) {
        // check preconditions
        if(word == null) {
            throw new IllegalArgumentException("Word cannot be null");
        }
        // replaces every non alphabetic with an empty string, regular expression used 
        String result = word.replaceAll("[^a-zA-Z]", "");
        result = result.toLowerCase();
        letterCount = new int[NUM_ALPHA];
        this.word = word;
        this.total = 0;
        for(int index = 0; index < result.length(); index++) {
            char current = result.charAt(index);
            // subtract by a and use ASCII conversions, ie: a = 97 (97 - 97 = 0), b = 98, c = 99...
            letterCount[current - START_ALPHA]++;
            total++;
        }
    }
    
    /**
     * Size() of the given letter inventory.
     * @return
     */
    public int size() {
        return total;
    }
    
    /**
     * Gets a letterCount based on a given character. Oracle java documentation for the
     * Character class method, "isLetter" :
     * https://docs.oracle.com/javase/8/docs/api/java/lang/Character.html#isLetter-char-
     * @param target
     * @return count of a certain letter
     */
    public int get(char target) {
        // check preconditions
        if (!Character.isLetter(target)) {
            throw new IllegalArgumentException("Must be a valid letter.");
        }
        int index = Character.toLowerCase(target) - START_ALPHA;
        return letterCount[index];
    }
    
    /*
     * Returns a boolean signaling whether the letter inventory is empty or not.
     */
    public boolean isEmpty() {
        return total == 0;
    }
    
    /*
     * Returns a string representation of the letter inventory.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (total == 0) {
            return "";
        } 
        for (int freq = 0; freq < letterCount.length; freq++) {
            int numLetters = letterCount[freq];
            char print = (char) (START_ALPHA + freq);
            for(int count = 0; count < numLetters; count++) {
                sb.append(print);
            }
        }
        return sb.toString();
    }
    /**
     * Add two letter inventories as per assignment instruction.
     * @param other letter inventory
     * @return the new letter inventory
     */
    public LetterInventory add(LetterInventory other) {
        // check precondition
        if (other == null) {
            throw new IllegalArgumentException("Letter inventory cannot be null.");
        }
        // build letter inventory
        LetterInventory result = new LetterInventory("");
        for (int i = 0; i < NUM_ALPHA; i++) {
            result.letterCount[i] = this.letterCount[i] + other.letterCount[i];
            result.total += result.letterCount[i];
        }
        return result;
    }
    
    /**
     * Subtract two letter inventories from each other.
     * @param other
     * @return new subtracted LetterInventory
     */
    public LetterInventory subtract(LetterInventory other) {
        // check preconditions
        if (other == null) {
            throw new IllegalArgumentException("Letter inventory cannot be null");
        }
        // build letter inventory
        LetterInventory result = new LetterInventory("");
        for (int i = 0; i < NUM_ALPHA; i++) {
            int diff = this.letterCount[i] - other.letterCount[i];
            // don't want negative, throw nul
            if (diff < 0) {
                return null;
            }
            // update properly
            result.letterCount[i] = diff;
            result.total += diff;
        }
        return result;
    }
    /**
     * Overriden version of OBJECT .equals method. Compares two LetterInventories.
     */
    public boolean equals(Object other) {
        // same reference
        if (this == other) {
            return true;
        }
        // not the same class..
        if(other == null || other.getClass() != getClass()) {
            return false;
        }
        LetterInventory o = (LetterInventory) other;
        // not the same amount of letters
        if (o.total != total) {
            return false;
        }
        // compare frequencies at each index
        for (int i = 0; i < letterCount.length; i++) {
            if (letterCount[i] != o.letterCount[i]) {
                return false;
            }
        }
        return true;
    }
}
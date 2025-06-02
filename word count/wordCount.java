public class wordCount {

    private static final int DEFAULT_CAPACITY = 13;
    private static Node[] table;

    //hash
    private static int hash(String word) {
        int hashNum = 0;
        for(int i = 0; i < word.length(); i++) {
            hashNum = (int)(((long) hashNum * DEFAULT_CAPACITY + word.charAt(i)) % DEFAULT_CAPACITY);
        }
        return hashNum;
    }

    public wordCount() {
        table = new Node[DEFAULT_CAPACITY];
    } 
    //count how many word of its kind are there
    public int countWord(String word) {
        int count = 0;
        int index = hash(word);
        Node curr = table[index];
        while(curr != null) {
            if(curr.data.getWord().equals(word)) {
                count++;
            }
            curr = curr.next;
        }
        return count;
    }
    //add word
    public void addWord(Word word) {
        int index = hash(word.getWord());
        Node newNode = new Node(word);
        newNode.next = table[index];
        table[index] = newNode;
    }

    public void printMostUsedWord() {
        System.out.println("Most used word: " + wordCount.mostUsedWord() + ", used: " + wordCount.wordFrq() + " times");
    }

    //find the frequency of the most used word
    private static int wordFrq() {
        int max = 0;
        int index = hash(wordCount.mostUsedWord());
        Node curr = table[index];
        while(curr != null) {
            if(curr.data.getCount() > max) {
                max = curr.data.getCount();
            }
            curr = curr.next;
        }
        return max;
    }
    
    //find the word that appear the most the file
    private static String mostUsedWord() {
        int max = 0;
        String a = null;
        for(int i = 0; i < DEFAULT_CAPACITY; i++) {
            Node curr = table[i];
            while(curr != null) {
                if(max < curr.data.getCount()) {
                    a = curr.data.getWord();
                    max = curr.data.getCount();
                }
                curr = curr.next;
            }
        }
        return a;
    }
}
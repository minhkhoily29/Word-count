public class Word {
    //create word with the number of its number in it

    private String entry;
    private int count;

    public Word(String entry, int count) {
        this.entry = entry;
        this.count = count;
    }

    public String getWord() {
        return entry;
    }

    public int getCount() {
        return count;
    }


}
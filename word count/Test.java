import java.io.*;
import java.util.Scanner;

public class Test {
    
    public static void main(String[] args) {
        System.out.println("Hi");
        wordCount wordcount = new wordCount();
        String line;
        String[] words;
        int count = 0;
        if(args.length > 0) {
            try{
                Scanner data = new Scanner(new File(args[0]));
                while(data.hasNextLine()) {
                    line = data.nextLine();
                    words = line.replaceAll("[^a-zA-Z0-9']", " ").split("\\s+");
                    for(int i = 0; i < words.length; i++){
                        String lowerCase = words[i].toLowerCase();
                        count = wordcount.countWord(lowerCase) + 1;
                        Word word = new Word(lowerCase, count);
                        wordcount.addWord(word);
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Count not find file");
            }
            
            wordcount.printMostUsedWord();
        } else {
            System.out.println("No file name given");
        }
    }
}
import java.util.HashMap;
import java.util.Map;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;

public class WordsNum {
    public static void main(String[] args){
        
        Map<String, Integer> mp = new HashMap<>();
        try {
            FileReader fr = new FileReader("EnglishPassage.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                line = line.trim();
                line = line.replaceAll("[^a-zA-Z]", " ");
                String[] words = line.split("\\s+");
                for(String word : words){
                    if(word.isBlank()) continue;
                    if(mp.containsKey(word)){
                        mp.put(word, mp.get(word) + 1);
                    } else{
                        mp.put(word, 1);
                    }
                }
            }
            System.out.println("the total number is " + mp.size());
            for(String key : mp.keySet()){
                int value = mp.get(key);
                System.out.println(key + ": " + value);
            }
        }catch (IOException e) {
            System.out.println(e);
        }
    }
}

package Capgemini;

/**
 * count_character_freq
 */
public class count_character_freq {

    public static void main(String[] args) {
        String s = "banana";
        int[] freq = new int[256];
        
        for(char ch : s.toCharArray()) {
            freq[ch]++;
        }
        for(int i = 0; i < 256; i++) {
            if(freq[i] > 0) {
                System.out.println((char) i + " : " + freq[i]);
            }
        }
    }
}
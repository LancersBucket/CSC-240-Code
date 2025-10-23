package Starters;
public class ShiftCipher {
    private String encoded;
    
    public ShiftCipher(String phrase, int shift) {
        encoded = phrase;
        encoded = shift(shift);
    }
    public String shift(int amount) {
        String str = "";
        for (int i = 0; i < encoded.length(); i++) {
            char letter = encoded.charAt(i);
            letter -= '0';
            letter += amount;
            letter += '0';
            str += letter;
        }
        return str;
    }
    public String toString() {
        return encoded;
    }
}
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Encoder {

    private static final String REFERENCE =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./";

    private final Map<Character, Integer> indexMap = new HashMap<>();

    public Encoder() {
        for (int i = 0; i < REFERENCE.length(); i++) {
            indexMap.put(REFERENCE.charAt(i), i);
        }
    }

    public String encode(String plainText) {

        Random random = new Random();

        int offset = random.nextInt(REFERENCE.length());
        char offsetChar = REFERENCE.charAt(offset);

        StringBuilder encoded = new StringBuilder();
        encoded.append(offsetChar);

        for (char c : plainText.toCharArray()) {

            if (!indexMap.containsKey(c)) {
                encoded.append(c);
                continue;
            }

            int plainIndex = indexMap.get(c);

            int encodedIndex =
                    (plainIndex - offset + REFERENCE.length())
                            % REFERENCE.length();

            encoded.append(REFERENCE.charAt(encodedIndex));
        }

        return encoded.toString();
    }

    public String decode(String encodedText) {

        if (encodedText == null || encodedText.isEmpty()) {
            return "";
        }

        char offsetChar = encodedText.charAt(0);
        int offset = indexMap.get(offsetChar);

        StringBuilder decoded = new StringBuilder();

        for (int i = 1; i < encodedText.length(); i++) {

            char c = encodedText.charAt(i);

            if (!indexMap.containsKey(c)) {
                decoded.append(c);
                continue;
            }

            int encodedIndex = indexMap.get(c);

            int plainIndex =
                    (encodedIndex + offset)
                            % REFERENCE.length();

            decoded.append(REFERENCE.charAt(plainIndex));
        }

        return decoded.toString();
    }

    public static void main(String[] args) {

        Encoder encoder = new Encoder();

        String plainText = "HELLO WORLD";

        String encoded = encoder.encode(plainText);
        String decoded = encoder.decode(encoded);

        System.out.println("Plain   : " + plainText);
        System.out.println("Encoded : " + encoded);
        System.out.println("Decoded : " + decoded);
    }
}
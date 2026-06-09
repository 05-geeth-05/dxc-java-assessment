import java.util.Random;

public class Encoder {

    private static final String TABLE =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./";

    public String encode(String plainText) {

        Random random = new Random();

        int offset = random.nextInt(TABLE.length());

        char offsetChar = TABLE.charAt(offset);

        StringBuilder encoded = new StringBuilder();

        encoded.append(offsetChar);

        for (char ch : plainText.toCharArray()) {

            int index = TABLE.indexOf(ch);

            if (index == -1) {
                encoded.append(ch);
            } else {
                int newIndex = (index - offset + TABLE.length())
                        % TABLE.length();

                encoded.append(TABLE.charAt(newIndex));
            }
        }

        return encoded.toString();
    }

    public String decode(String encodedText) {

        if (encodedText == null || encodedText.length() == 0) {
            return "";
        }

        char offsetChar = encodedText.charAt(0);

        int offset = TABLE.indexOf(offsetChar);

        if (offset == -1) {
            throw new IllegalArgumentException(
                    "Invalid encoded message");
        }

        StringBuilder decoded = new StringBuilder();

        for (int i = 1; i < encodedText.length(); i++) {

            char ch = encodedText.charAt(i);

            int index = TABLE.indexOf(ch);

            if (index == -1) {
                decoded.append(ch);
            } else {

                int originalIndex =
                        (index + offset) % TABLE.length();

                decoded.append(TABLE.charAt(originalIndex));
            }
        }

        return decoded.toString();
    }

    public static void main(String[] args) {

        Encoder encoder = new Encoder();

        String plainText = "HELLO WORLD";

        String encoded = encoder.encode(plainText);

        System.out.println("Plain Text : " + plainText);
        System.out.println("Encoded    : " + encoded);

        String decoded = encoder.decode(encoded);

        System.out.println("Decoded    : " + decoded);
    }
}

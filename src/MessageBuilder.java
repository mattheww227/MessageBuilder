public class MessageBuilder {
    private String message;
    private int numWords;

    public MessageBuilder(String startingWord) {
        message = startingWord;
        numWords = 1;

        String nextWord = getNextWord(startingWord);

        while (nextWord != null) {
            message += " " + nextWord;
            numWords++;
            nextWord = getNextWord(nextWord);
        }
    }

    public String getNextWord(String s)
    { /* implementation not shown */ }

    public String getAbbreviation() {
        String abbreviation = message.substring(0, 1);
        for (int i = 1; i < message.length() - 1; i++) {
            if (message.substring(i, i + 1).equals(" ")) {
                abbreviation += message.substring(i + 1, i + 2);
            }
        }
        return abbreviation;
    }
}
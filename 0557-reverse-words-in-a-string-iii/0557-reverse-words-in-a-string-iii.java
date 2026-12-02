class Solution {
    public String reverseWords(String s) {
        // split-->reverse-->join

        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i=0; i<words.length; i++) {
            StringBuilder reverseWord = new StringBuilder(words[i]);
            reverseWord.reverse();
            sb.append(reverseWord);

            if (i < words.length-1) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}
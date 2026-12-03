class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        // step1: do empty stringbuilder bnao 'sb1' and 'sb2'
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2= new StringBuilder();

        // step2: sb1 mei word1 append kro
        for (String s: word1) {
            sb1.append(s);
        }
        // step3: sb2 mei word2 append kro
        for (String s: word2) {
            sb2.append(s);
        }

        // step4: compare and return
        return sb1.toString().equals(sb2.toString());
    }
}
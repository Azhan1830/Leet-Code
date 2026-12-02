class Solution {
    public String restoreString(String s, int[] indices) {
        StringBuilder result = new StringBuilder();
        int n = s.length();

        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (indices[j] == i) {
                    result.append(s.charAt(j));
                    break;
                }
            }
        }

        return result.toString();
    }
}
class Solution {
    public String restoreString(String s, int[] indices) {
        /*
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
        */

        // optimal

        char[] chars = s.toCharArray();
        int n = s.length();

        for (int i=0; i<n; i++) {
            while (indices[i] != i) {
                int target = indices[i];

                // swap chars[i] and chars[target]
                char tempChar = chars[i];
                chars[i] = chars[target];
                chars[target] = tempChar;

                // swap indices[i] and indices[target]
                int tempIndices = indices[i];
                indices[i] = indices[target];
                indices[target] = tempIndices;
            }
        }

        // return new string
        return new String(chars);
    }
}
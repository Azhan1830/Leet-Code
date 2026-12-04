class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        // step1: make a new resultant array of "num1+num2" length
        int n = num1.length();
        int m = num2.length();
        int[] res = new int[n+m];

        // step2: main logic
        for (int i=n-1; i>=0; i--) {
            for (int j=m-1; j>=0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i+j;
                int p2 = i+j+1;

                int sum = mul + res[p2]; // purana carry jo p2 pe pada tha, use add krega
                res[p2] = sum % 10; // current digit store karo
                res[p1] += sum / 10; // carry ko left mei push krega
            }
        }

        // step3: resultant  array ko StringBuilder mein convert karna h  lekin leading zeroes skip kardo
        StringBuilder sb = new StringBuilder();
        for (int num: res) {
            // logic for skipping leading zeros
            if (sb.length() == 0 && num == 0) {
                continue;
            }
            sb.append(num);
        }

        // return final answer
        if (sb.length() == 0) {
            return "0";
        }
        else {
            return sb.toString();
        }
    }
}

class Solution {
    public String multiply(String num1, String num2) {

        int m = num1.length();
        int n = num2.length();

        if (m == 0 || n == 0 || "0".equals(num1) || "0".equals(num2)) {
            return "0";
        }

        if ("1".equals(num1)) return num2;
        if ("1".equals(num2)) return num1;

        // Maximum possible number of digits in the multiplication result
        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {

                // Convert characters into actual integer digits
                // Example: '5' - '0' = 5
                int product = (num1.charAt(i) - '0')
                            * (num2.charAt(j) - '0');

                // Add the value already present at the current position.
                // This is important because an earlier multiplication
                // might have already stored a digit at this position.
                product += result[i + j + 1];

                // Store the last digit of the product at the current position.
                // % 10 extracts the last digit.
                // Example: 15 % 10 = 5
                result[i + j + 1] = product % 10;

                // Store the carry at the previous position.
                // / 10 extracts the carry.
                // Example: 15 / 10 = 1
                // We use += because this position might already contain
                // a carry from another multiplication.
                result[i + j] += product / 10;
            }
        }

        // Convert the result array into a String
        StringBuilder sb = new StringBuilder();

        for (int r : result) {

            // Skip leading zeros because they are not needed in the answer
            if (sb.length() == 0 && r == 0) {
                continue;
            }

            sb.append(r);
        }

        return sb.toString();
    }
}

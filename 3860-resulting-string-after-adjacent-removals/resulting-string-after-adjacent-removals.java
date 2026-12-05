class Solution {
    public String resultingString(String s) {

        while (true) {
            String oldstr = s;
            StringBuilder newstr = new StringBuilder(s);

            for (int i = 0; i < newstr.length() - 1;) {

                if (Math.abs(newstr.charAt(i) - newstr.charAt(i + 1)) == 1 ||
                    Math.abs(newstr.charAt(i) - newstr.charAt(i + 1)) == 25) {

                    newstr.delete(i, i + 2);

                    if (i > 0) {
                        i--;
                    }
                }
                else {
                    i++;
                }
            }

            s = newstr.toString();

            if (oldstr.equals(s)) {
                return s;
            }
        }
    }
}
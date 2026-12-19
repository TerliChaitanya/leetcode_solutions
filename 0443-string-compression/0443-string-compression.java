
class Solution {
    public int compress(char[] chars) {
        int l = 0;
        int r = 0;
        while (r < chars.length) {
            char ch = chars[r];
            int count = 0;
            while (r < chars.length && chars[r] == ch) {
                count++;
                r++;
            }
            chars[l++] = ch;
            if (count > 1) {
                String num = String.valueOf(count);
                for (int i = 0; i < num.length(); i++) {
                    chars[l++] = num.charAt(i);
                }
            }
        }
        return l;
    }
}

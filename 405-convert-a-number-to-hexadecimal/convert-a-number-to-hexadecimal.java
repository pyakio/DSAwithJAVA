class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }

        char[] hex = {'0', '1', '2', '3', '4', '5', '6', '7',
                      '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        char[] result = new char[8];
        int i = 8;

        while (num != 0) {
            int remainder = num & 15;
            result[--i] = hex[remainder];
            num >>>= 4;
        }
        return new String(result, i, 8 - i);
    }
}
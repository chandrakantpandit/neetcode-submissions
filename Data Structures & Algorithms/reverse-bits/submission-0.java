class Solution {
    public int reverseBits(int n) {

        String s = String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
        StringBuilder sb = new StringBuilder(s);
        String rev = sb.reverse().toString();

        long ans= Long.parseLong(rev,2);
        return (int)ans;
    }
}

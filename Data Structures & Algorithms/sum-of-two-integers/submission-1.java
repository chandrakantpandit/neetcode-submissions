class Solution {
    public int getSum(int a, int b) {
        //recursive
        // if(b==0)
        //     return a;
        
        // return getSum(a^b,(a&b<<1);

        while(b !=0){
            int temp = (a&b)<<1;//carry
            a = a^b;
            b= temp;
        }
        return a;
    }
}

class Solution {
    public boolean isHappy(int num) {
        Set<Integer> set = new HashSet<>();


        while(num !=1 && !set.contains(num) ){
            set.add(num);
            num =square(num);
        }
        
        return num ==1? true:false;
    }


    private int square(int num){
        int result =0;

        while (num >0){
            int rem = num%10;
            result+=rem*rem;
            num = num/10;
        }
        return result;
    }
}

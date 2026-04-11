class Solution {
    public int minOperations(int[] nums) {
        int operations = 0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                int steps = 0;
                int increment = nums[i];
                while(!isPrime(increment)){
                    steps++;
                    increment++;
                }
                operations+=steps;
            }else{
                int steps = 0;
                int increment = nums[i];
                while(isPrime(increment)){
                    steps++;
                    increment++;
                }
                operations+=steps;
            }
        }
        return operations;
    }
    public boolean isPrime(int n){
        if(n==1){
            return false;
        }
        if(n==2 || n==3){
            return true;
        }
        if(n%2==0 || n%3==0){
            return false;
        }
        for(int i=5;i<=Math.sqrt(n);i+=6){
            if(n%i==0 || n%(i+2)==0){
                return false;
            }
        }
        return true;
    }
}
class Solution {
    static boolean isPrime(int n) {
        // code here
        int count=0;
        if(n<2){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==0){
            return true;
        }
        return false;
    }
}

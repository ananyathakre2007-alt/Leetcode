class Solution {
    public int numberOfSteps(int num) {
        return steps1(num,0);
    }
    static int steps1(int n,int steps){
        if(n==0){
            return steps;
        }
        if(n%2==0){
            return steps1(n/2,steps+1);
        }
        else{
            return steps1(n-1,steps+1);
        }
    }
}
class Solution {
    public int[] closestPrimes(int left, int right) {
         int first=-1;
        int second=-1;
        int diff=Integer.MAX_VALUE;

        for(int i=left;i<=right;i++) {
            if(isPrime(i)) {
                if(first!=-1&&i-first<diff) {
                    diff=i-first;
                    second=i;
                }
                first=i;
            }
        }

        if(second==-1)
            return new int[]{-1,-1};

        return new int[]{second-diff,second};
    }

    public boolean isPrime(int n) {
        if(n<2)
            return false;
            for(int i=2;i*i<=n;i++) {
            if(n%i== 0)
                return false;
        }

        return true;
    }
}
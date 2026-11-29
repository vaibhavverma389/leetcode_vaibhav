class Solution {
    public boolean canAliceWin(int n) {
        int a = 10;
        boolean alice = true;

        while (n >= a && a > 0) {
            n = n - a;
            a--;
            alice = !alice;
        }

        return !alice;
    }
}
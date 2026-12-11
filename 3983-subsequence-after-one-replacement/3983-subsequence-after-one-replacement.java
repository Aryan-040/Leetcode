class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int[] pref = new int[m + 1];
        int[] suff = new int[m + 1];

        pref[0] = -1;
        int p = 0;

        for (int i = 0; i < m; i++) {
            while (p < n && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p == n) {
                for (int j = i + 1; j <= m; j++)
                    pref[j] = -2;
                break;
            }
            pref[i + 1] = p;
            p++;
        }
        if (pref[m] != -2)
            return true;

        suff[m] = n;
        p = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            while (p >= 0 && t.charAt(p) != s.charAt(i)) {
                p--;
            }
            if (p < 0) {
                for (int j = i; j >= 0; j--)
                    suff[j] = -1;
                break;
            }
            suff[i] = p;
            p--;
        }
        for (int i = 0; i < m; i++) {
            if (pref[i] == -2 || suff[i + 1] == -1)
                continue;

            if (pref[i] + 1 < suff[i + 1]) {
                return true;
            }
        }
        return false;
    }
}
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(ab, lc);

        long left = 1L;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = countUgly(mid, la, lb, lc, ab, bc, ac, abc);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long countUgly(long x, long a, long b, long c,
                           long ab, long bc, long ac, long abc) {
        return (x / a) + (x / b) + (x / c)
             - (x / ab) - (x / bc) - (x / ac)
             + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        if (x == Long.MAX_VALUE || y == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long g = gcd(x, y);
        long res = (x / g) * y;
        // Guard against overflow beyond search upper bound
        if (x / g > Long.MAX_VALUE / y) {
            return Long.MAX_VALUE;
        }
        return res;
    }
}
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;

        long ab = safeLcm(a, b);
        long bc = safeLcm(b, c);
        long ac = safeLcm(a, c);
        long abc = safeLcm(ab, c);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = countUglyUpTo(mid, a, b, c, ab, bc, ac, abc);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUglyUpTo(
        long x,
        long a,
        long b,
        long c,
        long ab,
        long bc,
        long ac,
        long abc
    ) {
        long total = (x / a) + (x / b) + (x / c);
        if (ab > 0) total -= x / ab;
        if (bc > 0) total -= x / bc;
        if (ac > 0) total -= x / ac;
        if (abc > 0) total += x / abc;
        return total;
    }

    private long safeLcm(long x, long y) {
        if (x <= 0 || y <= 0) return -1;
        long g = gcd(x, y);
        long quotient = x / g;
        if (y > Long.MAX_VALUE / quotient) {
            return -1; // Exceeds long range; x / lcm will be 0 for any valid x
        }
        return quotient * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}
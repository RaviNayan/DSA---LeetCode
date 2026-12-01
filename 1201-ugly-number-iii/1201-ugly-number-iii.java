
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long high = 2_000_000_000L;
        long low = 1;

        long ab = lcm(a, b, high);
        long ac = lcm(a, c, high);
        long bc = lcm(b, c, high);

        long abc = ab > high ? high + 1 : lcm(ab, c, high);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / ac - mid / bc
                    + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b, long limit) {
        long g = gcd(a, b);
        a /= g;

        if (a > limit / b) {
            return limit + 1;
        }

        return a * b;
    }
}

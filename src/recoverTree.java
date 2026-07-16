// 1812. Determine Color of a Chessboard Square
public class recoverTree {
    public static void main(String[] args) {
        class Solution1812 {
            public boolean Main(String coordinates) {
                int col = coordinates.charAt(0) - 'a' + 1;
                int row = coordinates.charAt(1) - '0';
                return (col + row) % 2 != 0;
            }
        }

// 2351. First Letter to Appear Twice
        class Solution2351 {
            public char Main(String s) {
                boolean[] seen = new boolean[26];
                for (char c : s.toCharArray()) {
                    if (seen[c - 'a']) return c;
                    seen[c - 'a'] = true;
                }
                return ' ';
            }
        }

// 2525. Categorize Box According to Criteria
        class Solution2525 {
            public String Main(int length, int width, int height, int mass) {
                long volume = (long) length * width * height;
                boolean bulky = length >= 10000 || width >= 10000 || height >= 10000 || volume >= 1000000;
                boolean heavy = mass >= 100;

                if (bulky && heavy) return "Both";
                if (bulky) return "Bulky";
                if (heavy) return "Heavy";
                return "Neither";
            }
        }
    }
}
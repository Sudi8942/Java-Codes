
public class StringComp {
    public static String Compress(String s) {
        if (s == null || s.length() == 0) return s;

        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1));
                if (count > 1) sb.append(count);
                count = 1;
            }
        }
        sb.append(s.charAt(n - 1));
        if (count > 1) sb.append(count);

        return sb.toString();
    }

    public static void main(String args[]) {
        String s = "aaabbbcccdd";
        System.out.println("The compressed string = " + Compress(s));
    }
}
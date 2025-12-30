public class uc3 {
    public static String[] getOPattern() {
        return new String[] {
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        };
    }

    public static String[] getPPattern() {
        return new String[] {
                "******   ",
                "**    ** ",
                "**    ** ",
                "******   ",
                "**       ",
                "**       ",
                "**       "
        };
    }

    public static String[] getSPattern() {
        return new String[] {
                "  ****   ",
                "**       ",
                "**       ",
                "  ***    ",
                "      ** ",
                "      ** ",
                " ****    "
        };
    }

    public static void printBanner(String[] O, String[] O2, String[] P, String[] S) {
        for (int i = 0; i < 7; i++) {
            System.out.println(O[i] + " " + O2[i] + " " + P[i] + " " + S[i]);
        }
    }

    public static void main(String[] args) {
        String[] O = getOPattern();
        String[] O2 = getOPattern();
        String[] P = getPPattern();
        String[] S = getSPattern();

        printBanner(O, O2, P, S);
    }
}

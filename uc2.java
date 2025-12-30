public class uc2 {
    public static void main(String[] args) {
        String[] O = {
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        };
        String[] O2 = {
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        };
        String[] P = {
            "******   ",
            "**    ** ",
            "**    ** ",
            "******   ",
            "**       ",
            "**       ",
            "**       "
        };
        String[] S = {
            "  ****   ",
            "**       ",
            "**       ",
            "  ***    ",
            "      ** ",
            "      ** ",
            " ****    "
        };

        for(int i=0;i<7;i++){
            System.out.println(String.join(" ", O[i], O2[i], P[i], S[i]));
        }
    }
}
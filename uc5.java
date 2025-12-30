import java.util.HashMap;

public class uc5 {
    public static HashMap<Character, String[]> createCharacterMap(){
        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        });

        charMap.put('P', new String[]{
            "******   ",
            "**    ** ",
            "**    ** ",
            "******   ",
            "**       ",
            "**       ",
            "**       "
        });

        charMap.put('S', new String[]{
            "  ****   ",
            "**       ",
            "**       ",
            "  ***    ",
            "      ** ",
            "      ** ",
            " ****    "
        });

        return charMap;
    }

    public static void displayBanner(String message, HashMap<Character, String[]> charMap){
        int height = charMap.get(message.charAt(0)).length;

        for(int i=0;i<height;i++){
            String line = "";
            for(char ch:message.toCharArray()){
                String[] pattern = charMap.get(ch);
                line += pattern[i] + " ";
            }
            System.out.println(line);
        }
    }
    public static void main(String[] args) {
        HashMap<Character, String[]> charMap = createCharacterMap();
        displayBanner("OOPS", charMap);
    }
}

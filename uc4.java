public class uc4 {
    static class CharacterPatternMap{
        char character;
        String[] pattern;

        CharacterPatternMap(char character, String[] pattern){
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter(){
            return character;
        }

        public String[] getPattern(){
            return pattern;
        }
    };

    public static CharacterPatternMap[] createCharacterPatternsMaps(){
        CharacterPatternMap O = new CharacterPatternMap('O', new String[]{
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        });

        CharacterPatternMap P = new CharacterPatternMap('P', new String[]{
            "******   ",
            "**    ** ",
            "**    ** ",
            "******   ",
            "**       ",
            "**       ",
            "**       "
        });

        CharacterPatternMap S = new CharacterPatternMap('S', new String[]{
            "  ****   ",
            "**       ",
            "**       ",
            "  ***    ",
            "      ** ",
            "      ** ",
            " ****    "
        });

        return new CharacterPatternMap[]{O, P, S};
    }

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps){
        for(CharacterPatternMap charMap: charMaps){
            if(charMap.getCharacter() == ch){
                return charMap.getPattern();
            }
        }
        return new String[0];
    }

    public static void printMessage(String message, CharacterPatternMap[] charMaps){
        int height = getCharacterPattern(message.charAt(0),charMaps).length;

        for(int i=0;i<height;i++){
            String line = "";

            for(char ch:message.toCharArray()){
                String[] pattern = getCharacterPattern(ch, charMaps);
                line += pattern[i] + " ";
            }
            System.out.println(line);
        }
    }
    public static void main(String[] args) {
        CharacterPatternMap[] charMaps = createCharacterPatternsMaps();
        printMessage("OOPS", charMaps);
    }
}

class CharacterPatternMap {
    private char character;
    private String[] pattern;

    public CharacterPatternMap(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    public char getCharacter() {
        return character;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class OopsBannerApp {
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];
        charMaps[0] = new CharacterPatternMap('O', getOPattern());
        charMaps[1] = new CharacterPatternMap('P', getPPattern());
        charMaps[2] = new CharacterPatternMap('S', getSPattern());
        charMaps[3] = new CharacterPatternMap('O', getOPattern());
        return charMaps;
    }

    public static String[] getOPattern(){
        return new String[] {
            "   ***   ",
            "  ** **  ",
            "**     **",
            "**     **",
            "**     **",
            "  ** **  ",
            "   ***   "
        };
    }

    public static String[] getPPattern(){
        return new String[] {
            "*****    ",
            "*     *  ",
            "*     *  ",
            "*****    ",
            "*        ",
            "*        ",
            "*        "
        };
    }

    public static String[] getSPattern(){
        return new String[] {
            " *****   ",
            "**       ",
            "**       ",
            " *****   ",
            "     **  ",
            "**   **  ",
            "  ***    "
        };
    }

    public static CharacterPatternMap getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map;
            }
        }
        return null;
    }

    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        for (int line = 0; line < 7; line++) {
            StringBuilder bannerLine = new StringBuilder();
            for (char ch : message.toCharArray()) {
                CharacterPatternMap charMap = getCharacterPattern(ch, charMaps);
                if (charMap != null) {
                    bannerLine.append(charMap.getPattern()[line]).append("  ");
                } else {
                    bannerLine.append("         ");
                }
            }
            System.out.println(bannerLine.toString());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        printMessage("OOPS", charMaps);
    }
}

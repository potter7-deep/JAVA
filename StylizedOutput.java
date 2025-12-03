package JAVA;
public class StylizedOutput {
    public static void main(String[] args) {
        String input = "C026-01-0793/2024";
        int height = 7;

        StringBuilder[] lines = new StringBuilder[height];
        for (int i = 0; i < height; i++) {
            lines[i] = new StringBuilder();
        }

        for (char ch : input.toCharArray()) {
            String[] pattern = getPattern(ch);
            for (int i = 0; i < height; i++) {
                lines[i].append(pattern[i]).append("  ");
            }
        }

        for (StringBuilder line : lines) {
            System.out.println(line.toString());
        }
    }

    public static String[] getPattern(char ch) {
        switch (ch) {
            case 'C':
                return new String[]{
                    "  *****    ",
                    " *         ",
                    "*          ",
                    "*          ",
                    "*          ",
                    " *         ",
                    "  *****    "
                };
            case '0':
                return new String[]{
                    "  *****    ",
                    " *     *   ",
                    "*       *  ",
                    "*       *  ",
                    "*       *  ",
                    " *     *   ",
                    "  *****    "
                };
            case '2':
                return new String[]{
                    "  *****  ",
                    "      *  ",
                    "     *   ",
                    "   **    ",
                    "  *      ",
                    " *       ",
                    "  *****  "
                };
            case '6':
                return new String[]{
                    "     ****  ",
                    "    *      ",
                    "   *       ",
                    "   *****   ",
                    "  *    *   ",
                    "  *    *   ",
                    "   ****    "
                };
            case '-':
                return new String[]{
                    "     ",
                    "     ",
                    "     ",
                    "*****",
                    "     ",
                    "     ",
                    "     "
                };
            case '1':
                return new String[]{
                    "   *     ",
                    "  **     ",
                    " * *     ",
                    "   *     ",
                    "   *     ",
                    "   *     ",
                    " *****   "
                };
            case '7':
                return new String[]{
                    "  *****  ",
                    "     *   ",
                    "    *    ",
                    "   *     ",
                    "  *      ",
                    " *       ",
                    "*        "
                };
            case '9':
                return new String[]{
                    "  *****  ",
                    " *     *   ",
                    "*     *    ",
                    " *****   ",
                    "     *   ",
                    "    *    ",
                    "****    "
                };
            case '3':
                return new String[]{
                    "  *****  ",
                    "      *  ",
                    "     *   ",
                    "  ****   ",
                    "     *   ",
                    "      *  ",
                    "  *****  "
                };
            case '/':
                return new String[]{
                    "      *  ",
                    "     *   ",
                    "    *    ",
                    "   *     ",
                    "  *      ",
                    " *       ",
                    "*        "
                };
            case '4':
                return new String[]{
                    "      *    ",
                    "     **    ",
                    "    * *    ",
                    "   *  *    ",
                    "   ******  ",
                    "      *    ",
                    "      *    "
                };
            default:
                return new String[]{
                    " ??????  ",
                    " ??????  ",
                    " ??????  ",
                    " ??????  ",
                    " ??????  ",
                    " ??????  ",
                    " ??????  "
                };
        }
    }
}

import java.util.Scanner;

class Main {

    public static void main (String[] args) {
        // keep this function call here
        Scanner s = new Scanner(System.in);
        System.out.println(CodingChallenge(s.nextLine()));
    }

    public static String CodingChallenge(String str) {
        return matrixToStr(codingChallenge(strToMatrix(str)));
    }

    public static boolean[][] codingChallenge(boolean[][] points) {

        //I think that this way is good, but it can be done without creating new array
        boolean[][] result = new boolean[points.length][points[0].length];

        for (var i = 0; i < points.length; ++i) {
            for (var j = 0; j < points[i].length; ++j) {
                int countOfNeighbours = calculateNeighbourCount(points, j, i);

                if (points[i][j]) {
                    result[i][j] = countOfNeighbours >= 2 && countOfNeighbours <= 3;
                } else {
                    result[i][j] = countOfNeighbours == 3;
                }
            }
        }

        return result;
    }

    //000_111_000
    public static int calculateNeighbourCount(boolean[][] points, int x, int y) {
        int count = 0;

        int startX = x - 1 >= 0 ? x - 1 : x;
        int endX = x + 1 < points[0].length ? x + 1 : x;
        int startY = y - 1 >= 0 ? y - 1 : y;
        int endY = y + 1 < points.length ? y + 1 : y;

        for (int i = startY; i <= endY; ++i) {
            for (int j = startX; j <= endX; ++j) {
                if (points[i][j] && (j != x || i != y)) {
                    ++count;
                }
            }
        }

        return count;
    }

    public static String matrixToStr(boolean[][] array) {
        StringBuilder stringBuilder = new StringBuilder();
        for (var i = 0; i < array.length; ++i) {
            for (var j = 0; j < array[i].length; ++j) {
                stringBuilder.append(array[i][j] ? 1 : 0);
            }
            if (i != array.length - 1) {
                stringBuilder.append("_");
            }
        }
        return stringBuilder.toString();
    }

    public static boolean[][] strToMatrix(String input) {
        String[] arrayStr = input.split("_");
        boolean[][] array = new boolean[arrayStr.length][arrayStr[0].length()];

        for (var i = 0; i < arrayStr.length; ++i) {
            var str = arrayStr[i].toCharArray();
            for (var j = 0; j < str.length; ++j) {
                array[i][j] = str[j] == '1';
            }
        }
        return array;
    }
}
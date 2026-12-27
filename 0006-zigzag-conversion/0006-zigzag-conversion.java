class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        char[][] arr = new char[numRows][s.length()];

        int row = 0, col = 0;
        int dir = 1;

        for (int i = 0; i < s.length(); i++) {

            arr[row][col] = s.charAt(i);

            if (row == 0) {
                dir = 1;
            }
            else if (row == numRows - 1) {
                dir = -1;
            }

            if (dir == 1) {
                row++;
            }
            else {
                row--;
                col++;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < s.length(); j++) {
                if (arr[i][j] != '\0') {
                    ans.append(arr[i][j]);
                }
            }
        }

        return ans.toString();
    }
}
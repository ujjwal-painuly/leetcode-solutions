
class Spreadsheet {

    int[][] arr;

    public Spreadsheet(int rows) {
        arr = new int[rows][26];
    }

    public void setCell(String cell, int value) {

        int col = cell.charAt(0) - 'A';
        int row = Integer.parseInt(cell.substring(1)) - 1;

        arr[row][col] = value;
    }

    public void resetCell(String cell) {

        int col = cell.charAt(0) - 'A';
        int row = Integer.parseInt(cell.substring(1)) - 1;

        arr[row][col] = 0;
    }

    public int getValue(String formula) {

        formula = formula.substring(1);

        int index = formula.indexOf('+');

        String x = formula.substring(0, index);
        String y = formula.substring(index + 1);

        int a = 0;
        int b = 0;

        // Check X
        if (x.charAt(0) >= 'A' && x.charAt(0) <= 'Z') {

            int col = x.charAt(0) - 'A';
            int row = Integer.parseInt(x.substring(1)) - 1;

            a = arr[row][col];

        } else {
            a = Integer.parseInt(x);
        }

        // Check Y
        if (y.charAt(0) >= 'A' && y.charAt(0) <= 'Z') {

            int col = y.charAt(0) - 'A';
            int row = Integer.parseInt(y.substring(1)) - 1;

            b = arr[row][col];

        } else {
            b = Integer.parseInt(y);
        }

        return a + b;
    }
}

//Let's overextractmethod here :)

void main() throws IOException {
    List<String> linesOfMap = Files.readAllLines(Path.of("resources", "squares.txt"));
    System.out.println(countSquares(linesOfMap));
    System.out.println(countTiltedSquares(linesOfMap));
}

record Point(int row, int column) {}

private static int countSquares(List<String> grid) {
    int count = 0;

    for (int row = 0; row < grid.size(); row++) {
        String top = grid.get(row);

        for (int left = 0; left < top.length(); left++) {
            if (top.charAt(left) != '#') continue;

            for (int right = left + 1; right < top.length(); right++) {
                if (top.charAt(right) != '#') continue;

                int side = right - left;
                if (hasTreeSquare(grid, row, left, side)) {
                    count++;
                }
            }
        }
    }

    return count;
}


private static int countTiltedSquares(List<String> grid) {
    List<Point> trees = new ArrayList<>();

    for (int row = 0; row < grid.size(); row++) {
        for (int column = 0; column < grid.get(row).length(); column++) {
            if (grid.get(row).charAt(column) == '#') {
                trees.add(new Point(row, column));
            }
        }
    }

    Set<List<Point>> squares = new HashSet<>();

    for (int i = 0; i < trees.size(); i++) {
        for (int j = i + 1; j < trees.size(); j++) {
            Point a = trees.get(i);
            Point b = trees.get(j);

            int dr = b.row() - a.row();
            int dc = b.column() - a.column();

            tryAddSquare(grid, a, b, -dc, dr, squares);
            tryAddSquare(grid, a, b, dc, -dr, squares);
        }
    }

    return squares.size();
}

private static void tryAddSquare(
        List<String> grid,
        Point a,
        Point b,
        int offsetRow,
        int offsetColumn,
        Set<List<Point>> squares) {

    Point c = new Point(b.row() + offsetRow, b.column() + offsetColumn);
    Point d = new Point(a.row() + offsetRow, a.column() + offsetColumn);

    List<Point> corners = new ArrayList<>(List.of(a, b, c, d));
    if (!hasTreeSquare(grid, corners)) {
        return;
    }

    // Sorting makes the same square have the same key regardless of discovery order.
    corners.sort(Comparator.comparingInt(Point::row)
            .thenComparingInt(Point::column));
    squares.add(List.copyOf(corners));
}

private static boolean hasTreeSquare(
        List<String> grid, int topRow, int leftColumn, int side) {

    if (side <= 0 || topRow < 0 || topRow >= grid.size() || leftColumn < 0) {
        return false;
    }

    int bottomRow = topRow + side;
    int rightColumn = leftColumn + side;

    if (bottomRow >= grid.size()
            || rightColumn >= grid.get(topRow).length()
            || rightColumn >= grid.get(bottomRow).length()) {
        return false;
    }

    return grid.get(topRow).charAt(leftColumn) == '#'
            && grid.get(topRow).charAt(rightColumn) == '#'
            && grid.get(bottomRow).charAt(leftColumn) == '#'
            && grid.get(bottomRow).charAt(rightColumn) == '#';
}

private static boolean hasTreeSquare(List<String> grid, List<Point> corners) {
    if (corners.size() != 4) {
        return false;
    }

    for (Point point : corners) {
        if (point.row() < 0 || point.row() >= grid.size()) {
            return false;
        }

        String row = grid.get(point.row());
        if (point.column() < 0 || point.column() >= row.length()
                || row.charAt(point.column()) != '#') {
            return false;
        }
    }

    return true;
}

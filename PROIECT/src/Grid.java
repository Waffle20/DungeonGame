import java.util.ArrayList;
import java.util.Random;

public class Grid extends ArrayList<ArrayList<Cell>> {
    private int rows;
    private int cols;
    private Character player;
    private Cell currentCell;
    private CellEntityType last;

    private Grid(int rows, int cols,boolean sig) {
        this.rows = rows;
        this.cols = cols;
        generateGrid(rows, cols,sig);
    }

    public static Grid createGrid(int rows, int cols,boolean sig) {
        if (rows > 10 || cols > 10) {
            throw new IllegalArgumentException("Dimensiunile maxime sunt 10x10.");
        }
        return new Grid(rows, cols,sig);
    }

    private void generateGrid(int rows, int cols,boolean sig) {
        for (int i = 0; i < rows; i++) {
            ArrayList<Cell> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                row.add(new Cell(i, j, CellEntityType.VOID));
            }
            this.add(row);
        }

        last = CellEntityType.VOID;
        if (sig) {
            placeEntities();
        }
        else {
            currentCell = this.get(0).get(0);
            currentCell.setType(CellEntityType.PLAYER);
            currentCell.setVisited(true);
        }
    }
    public static Grid generateFixedGrid() {
        int rows = 5;
        int cols = 5;

        Grid grid = new Grid(rows, cols,false);

        CellEntityType[][] predefinedConfig = {
                {CellEntityType.PLAYER, CellEntityType.ENEMY, CellEntityType.VOID, CellEntityType.SANCTUARY, CellEntityType.VOID},
                {CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.SANCTUARY, CellEntityType.VOID},
                {CellEntityType.SANCTUARY, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID},
                {CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.ENEMY},
                {CellEntityType.VOID, CellEntityType.VOID, CellEntityType.VOID, CellEntityType.SANCTUARY, CellEntityType.PORTAL}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid.get(i).get(j).setType(predefinedConfig[i][j]);

            }
        }
        return grid;
    }
    private void placeEntities() {
        Random random = new Random();

        int playerX = random.nextInt(rows);
        int playerY = random.nextInt(cols);
        currentCell = this.get(playerX).get(playerY);
        currentCell.setType(CellEntityType.PLAYER);
        currentCell.setVisited(true);

        placeRandomEntities(CellEntityType.SANCTUARY, 2);
        placeRandomEntities(CellEntityType.ENEMY, 4);
        placeRandomEntities(CellEntityType.PORTAL, 1);
    }

    private void placeRandomEntities(CellEntityType type, int count) {
        Random random = new Random();
        int placed = 0;

        while (placed < count) {
            int x = random.nextInt(rows);
            int y = random.nextInt(cols);
            Cell cell = this.get(x).get(y);

            if (cell.getType() == CellEntityType.VOID) {
                cell.setType(type);
                placed++;
            }
        }
    }

    public void goNorth() throws ImpossibleMoveException {
        if (currentCell.getX() - 1 < 0) {
            throw new ImpossibleMoveException("Nu te poti deplasa in afara hartii (NORTH).");
        }
        movePlayer(currentCell.getX() - 1, currentCell.getY());
    }

    public void goSouth() throws ImpossibleMoveException {
        if (currentCell.getX() + 1 >= rows) {
            throw new ImpossibleMoveException("Nu te poti deplasa in afara hartii (SOUTH).");
        }
        movePlayer(currentCell.getX() + 1, currentCell.getY());
    }

    public void goWest() throws ImpossibleMoveException {
        if (currentCell.getY() - 1 < 0) {
            throw new ImpossibleMoveException("Nu te poti deplasa in afara hartii (WEST).");
        }
        movePlayer(currentCell.getX(), currentCell.getY() - 1);
    }

    public void goEast() throws ImpossibleMoveException {
        if (currentCell.getY() + 1 >= cols) {
            throw new ImpossibleMoveException("Nu te poti deplasa in afara hartii (EAST).");
        }
        movePlayer(currentCell.getX(), currentCell.getY() + 1);
    }

    public void movePlayer(int newX, int newY) {
        currentCell.setVisited(true);
        currentCell.setType(CellEntityType.VOID);
        currentCell = this.get(newX).get(newY);
        last= currentCell.getType();
        currentCell.setVisited(true);
        currentCell.setType(CellEntityType.PLAYER);
    }
    public CellEntityType getlast() {
        return last;
    }
    public void displayGrid() {
        for (ArrayList<Cell> row : this) {
            for (Cell cell : row) {
                if(cell.isVisited()) {
                    switch (cell.getType()) {
                        case PLAYER -> System.out.print("P  ");
                        case SANCTUARY -> System.out.print("S  ");
                        case ENEMY -> System.out.print("E  ");
                        case PORTAL -> System.out.print("F  ");
                        case VOID -> System.out.print(cell.isVisited() ? "V  " : "N  ");
                    }
                }
                else {
                        System.out.print("N  ");
                }
            }
            System.out.println();
        }
    }
}

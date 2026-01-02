package ui;

public enum CellType {

    ROCK("#555555"),
    TREE("#2E7D32"),
    GRASS("#81C784"),
    HERBIVORE("#FFD54F"),
    PREDATOR("#E53935"),
    EMPTY_CELL("#FFFFFF");

    private final String color;

    CellType(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}

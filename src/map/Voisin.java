package map;

public enum Voisin {
    DROITE(1, 0),
    BAS(0, 1),
    GAUCHE(-1, 0),
    HAUT(0, -1);

    private int deltaX, deltaY;

    public int getDeltaX() {
        return deltaX;
    }

    public int getDeltaY() {
        return deltaY;
    }

    private Voisin(int x, int y) {
        deltaX = x;
        deltaY = y;
    }
}
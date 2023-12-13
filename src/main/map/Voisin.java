package main.map;

public enum Voisin {
    DROITE(0, 1),
    BAS(1, 0),
    GAUCHE(0, -1),
    HAUT(-1, 0);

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
package javafx;

import javafx.scene.paint.Color;
import map.CellInfo;

public enum CaseInfo {
    EMPTY(CellInfo.EMPTY, Color.LIGHTBLUE, null), 
    WALL(CellInfo.WALL, Color.GREY, null),
    MONSTER(CellInfo.MONSTER, Color.LIGHTBLUE, "M"),
    HUNTER(CellInfo.HUNTER, Color.LIGHTBLUE, "H"),
    EXIT(CellInfo.EXIT, Color.LIGHTBLUE, "E");
    // UNKNOW(null, Color.BLACK, null);

    private CellInfo cellInfo;
    private Color color;
    private String title;
    
    CaseInfo(CellInfo cellInfo, Color color, String title) {
        this.cellInfo = cellInfo;
        this.color = color;
        this.title = title;
    }

    public CellInfo getCellInfo() {
        return cellInfo;
    }

    public Color getColor() {
        return color;
    }

    public String getTitle() {
        return title;
    }

}

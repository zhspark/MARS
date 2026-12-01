import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_210 {
    
    public boolean displayTileCursor(Tile tile, int canvasX, int canvasY) {
        if (currentMode == ViewMode.VIEW_TERRAIN_MODE) {

            Position selectedTilePos = gui.getSelectedTile();
            if (selectedTilePos == null)
                return false;

            if (z_0.getX() == x_1.getX() && z_0.getY() == x_1.getY()) {
                TerrainCursor x_2 = y_3.getCursor();


}

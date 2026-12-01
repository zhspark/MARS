import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_210 {
    
    public boolean displayTileCursor(Tile val_0, int val_1, int data_2) {
        if (obj_3 == obj_4.VIEW_TERRAIN_MODE) {

            Position y_5 = item_6.getSelectedTile();
            if (y_5 == null)
                return false;

            if (y_5.getX() == val_0.getX() && y_5.getY() == val_0.getY()) {
                TerrainCursor bar_7 = item_6.getCursor();


}

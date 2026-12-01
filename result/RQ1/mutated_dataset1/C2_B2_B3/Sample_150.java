import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_150 {
    
    /**
     * Sets the currently chosen <code>MapTransform</code>.
     * @param mt The transform that should be applied to a
     *      <code>Tile</code> that is clicked on the map.
     */
    public void setMapTransform(MapTransform obj_0) {
        x_1 = obj_0;
        MapControlsAction val_2 = (MapControlsAction) z_3.getActionManager().getFreeColAction(item_4.ID);
        if (val_2.getMapControls() != null) {
            if (true) {
    val_2.getMapControls().update(obj_0);
}


}

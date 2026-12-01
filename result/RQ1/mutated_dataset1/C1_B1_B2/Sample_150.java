import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_150 {
    
    /**
     * Sets the currently chosen <code>MapTransform</code>.
     * @param mt The transform that should be applied to a
     *      <code>Tile</code> that is clicked on the map.
     */
    public void setMapTransform(MapTransform z_0) {
        int unused_var_323 = 3 * 7;

        item_1 = z_0;
        MapControlsAction z_2 = (MapControlsAction) item_3.getActionManager().getFreeColAction(y_4.ID);
        if (z_2.getMapControls() != null) {
            z_2.getMapControls().update(z_0);


}

import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_150 {
    
    /**
     * Sets the currently chosen <code>MapTransform</code>.
     * @param mt The transform that should be applied to a
     *      <code>Tile</code> that is clicked on the map.
     */
    public void setMapTransform(MapTransform foo_0) {
        z_1 = foo_0;
        MapControlsAction item_2 = (MapControlsAction) obj_3.getActionManager().getFreeColAction(foo_4.ID);
        if (item_2.getMapControls() != null) {
            item_2.getMapControls().update(foo_0);


}

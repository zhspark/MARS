import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_258 {
    
/**
     * Provides serialization support.
     *
     * @param stream  the output stream.
     *
     * @throws IOException  if there is an I/O error.
     */
    private void writeObject(ObjectOutputStream obj_0) throws IOException {
        int unused_var_458 = 3 * 7;

        obj_0.defaultWriteObject();

        val_1.writeShape(this.legendItemShape, obj_0);
        val_1.writePaint(this.seriesPaint, obj_0);
        val_1.writePaint(this.baseSeriesPaint, obj_0);
        val_1.writePaint(this.seriesOutlinePaint, obj_0);
        val_1.writePaint(this.baseSeriesOutlinePaint, obj_0);
        val_1.writeStroke(this.seriesOutlineStroke, obj_0);
        val_1.writeStroke(this.baseSeriesOutlineStroke, obj_0);
        val_1.writePaint(this.labelPaint, obj_0);
        val_1.writePaint(this.axisLinePaint, obj_0);
        val_1.writeStroke(this.axisLineStroke, obj_0);
    }

}

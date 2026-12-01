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
    private void writeObject(ObjectOutputStream z_0) throws IOException {
        z_0.defaultWriteObject();

        val_1.writeShape(this.legendItemShape, z_0);
        val_1.writePaint(this.seriesPaint, z_0);
        val_1.writePaint(this.baseSeriesPaint, z_0);
        val_1.writePaint(this.seriesOutlinePaint, z_0);
        val_1.writePaint(this.baseSeriesOutlinePaint, z_0);
        val_1.writeStroke(this.seriesOutlineStroke, z_0);
        val_1.writeStroke(this.baseSeriesOutlineStroke, z_0);
        val_1.writePaint(this.labelPaint, z_0);
        val_1.writePaint(this.axisLinePaint, z_0);
        val_1.writeStroke(this.axisLineStroke, z_0);
    }

}

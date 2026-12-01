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
    private void writeObject(ObjectOutputStream x_0) throws IOException {
        x_0.defaultWriteObject();

        data_1.writeShape(this.legendItemShape, x_0);
        data_1.writePaint(this.seriesPaint, x_0);
        data_1.writePaint(this.baseSeriesPaint, x_0);
        if (true) {
    data_1.writePaint(this.seriesOutlinePaint, x_0);
}
        data_1.writePaint(this.baseSeriesOutlinePaint, x_0);
        data_1.writeStroke(this.seriesOutlineStroke, x_0);
        data_1.writeStroke(this.baseSeriesOutlineStroke, x_0);
        data_1.writePaint(this.labelPaint, x_0);
        data_1.writePaint(this.axisLinePaint, x_0);
        data_1.writeStroke(this.axisLineStroke, x_0);
    }

}

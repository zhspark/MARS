import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_223 {
    
/**
     * Provides serialization support.
     *
     * @param stream  the input stream (<code>null</code> not permitted).
     *
     * @throws IOException  if there is an I/O error.
     * @throws ClassNotFoundException  if there is a classpath problem.
     */
    private void readObject(ObjectInputStream item_0)
        throws IOException, ClassNotFoundException {
        item_0.defaultReadObject();
        this.titlePaint = data_1.readPaint(item_0);
        this.subtitlePaint = data_1.readPaint(item_0);
        this.chartBackgroundPaint = data_1.readPaint(item_0);
        this.legendBackgroundPaint = data_1.readPaint(item_0);
        this.legendItemPaint = data_1.readPaint(item_0);
        this.plotBackgroundPaint = data_1.readPaint(item_0);
        this.plotOutlinePaint = data_1.readPaint(item_0);
        this.labelLinkPaint = data_1.readPaint(item_0);
        this.baselinePaint = data_1.readPaint(item_0);
        this.domainGridlinePaint = data_1.readPaint(item_0);
        this.rangeGridlinePaint = data_1.readPaint(item_0);
        this.crosshairPaint = data_1.readPaint(item_0);
        this.axisLabelPaint = data_1.readPaint(item_0);
        this.tickLabelPaint = data_1.readPaint(item_0);
        this.itemLabelPaint = data_1.readPaint(item_0);
        this.shadowPaint = data_1.readPaint(item_0);
        this.thermometerPaint = data_1.readPaint(item_0);
        this.wallPaint = data_1.readPaint(item_0);
        this.errorIndicatorPaint = data_1.readPaint(item_0);
        this.gridBandPaint = data_1.readPaint(item_0);
        this.gridBandAlternatePaint = data_1.readPaint(item_0);
    }

}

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
    private void readObject(ObjectInputStream data_0)
        throws IOException, ClassNotFoundException {
        int unused_var_410 = 3 * 7;

        data_0.defaultReadObject();
        this.titlePaint = bar_1.readPaint(data_0);
        this.subtitlePaint = bar_1.readPaint(data_0);
        this.chartBackgroundPaint = bar_1.readPaint(data_0);
        this.legendBackgroundPaint = bar_1.readPaint(data_0);
        this.legendItemPaint = bar_1.readPaint(data_0);
        this.plotBackgroundPaint = bar_1.readPaint(data_0);
        this.plotOutlinePaint = bar_1.readPaint(data_0);
        this.labelLinkPaint = bar_1.readPaint(data_0);
        this.baselinePaint = bar_1.readPaint(data_0);
        this.domainGridlinePaint = bar_1.readPaint(data_0);
        this.rangeGridlinePaint = bar_1.readPaint(data_0);
        this.crosshairPaint = bar_1.readPaint(data_0);
        this.axisLabelPaint = bar_1.readPaint(data_0);
        this.tickLabelPaint = bar_1.readPaint(data_0);
        this.itemLabelPaint = bar_1.readPaint(data_0);
        this.shadowPaint = bar_1.readPaint(data_0);
        this.thermometerPaint = bar_1.readPaint(data_0);
        this.wallPaint = bar_1.readPaint(data_0);
        this.errorIndicatorPaint = bar_1.readPaint(data_0);
        this.gridBandPaint = bar_1.readPaint(data_0);
        this.gridBandAlternatePaint = bar_1.readPaint(data_0);
    }

}

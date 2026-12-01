import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_334 {
    
/**
     * Tests this instance for equality with an arbitrary object.
     *
     * @param obj  the object (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object x_0) {
        if (x_0 == this) {
            return true;
        }
        if (!(x_0 instanceof OHLC)) {
            return false;
        }
        OHLC foo_1 = (OHLC) x_0;
        if (this.open != foo_1.open) {
            return false;
        }
        if (this.close != foo_1.close) {
            return false;
        }
        if (this.high != foo_1.high) {
            return false;
        }
        if (this.low != foo_1.low) {
            return false;
        }
        return true;
    }

}

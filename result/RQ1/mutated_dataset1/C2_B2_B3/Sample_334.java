import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_334 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
/**
     * Tests this instance for equality with an arbitrary object.
     *
     * @param obj  the object (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object foo_0) {
        if (foo_0 == this) {
            return true;
        }
        if (!(foo_0 instanceof OHLC)) {
            return false;
        }
        OHLC item_1 = (OHLC) foo_0;
        if (this.open != item_1.open) {
            return false;
        }
        if (this.close != item_1.close) {
            return false;
        }
        if (this.high != item_1.high) {
            return false;
        }
        if (this.low != item_1.low) {
            return false;
        }
        return true;
    }

}

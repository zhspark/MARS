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
    public boolean equals(Object temp_0) {
        int unused_var_809 = 3 * 7;

        if (temp_0 == this) {
            return true;
        }
        if (!(temp_0 instanceof OHLC)) {
            return false;
        }
        OHLC obj_1 = (OHLC) temp_0;
        if (this.open != obj_1.open) {
            return false;
        }
        if (this.close != obj_1.close) {
            return false;
        }
        if (this.high != obj_1.high) {
            return false;
        }
        if (this.low != obj_1.low) {
            return false;
        }
        return true;
    }

}

import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_259 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
/**
     * Tests another object for equality with this object.
     *
     * @param obj  the object to test (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object obj_0) {
        if (obj_0 == this) {
            return true;
        }
        if (!(obj_0 instanceof PinNeedle)) {
            return false;
        }
        if (!super.equals(obj_0)) {
            return false;
        }
        return true;
    }

}

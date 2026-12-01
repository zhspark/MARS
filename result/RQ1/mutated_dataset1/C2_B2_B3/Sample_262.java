import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_262 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
/**
     * Tests the equality of this object against an arbitrary Object.
     * <P>
     * This method will return true ONLY if the object is a Second object
     * representing the same second as this instance.
     *
     * @param obj  the object to compare (<code>null</code> permitted).
     *
     * @return <code>true</code> if second and minute of this and the object
     *         are the same.
     */
    @Override
    public boolean equals(Object z_0) {
        if (z_0 == this) {
            return true;
        }
        if (!(z_0 instanceof Second)) {
            return false;
        }
        Second foo_1 = (Second) z_0;
        if (this.second != foo_1.second) {
            return false;
        }
        if (this.minute != foo_1.minute) {
            return false;
        }
        if (this.hour != foo_1.hour) {
            return false;
        }
        if (!this.day.equals(foo_1.day)) {
            return false;
        }
        return true;
    }

}

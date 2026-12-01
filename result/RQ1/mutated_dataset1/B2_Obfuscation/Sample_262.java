import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_262 {
    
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
    public boolean equals(Object temp_0) {
        if (temp_0 == this) {
            return true;
        }
        if (!(temp_0 instanceof Second)) {
            return false;
        }
        Second obj_1 = (Second) temp_0;
        if (this.second != obj_1.second) {
            return false;
        }
        if (this.minute != obj_1.minute) {
            return false;
        }
        if (this.hour != obj_1.hour) {
            return false;
        }
        if (!this.day.equals(obj_1.day)) {
            return false;
        }
        return true;
    }

}

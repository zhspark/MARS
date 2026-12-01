import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_361 {
    
public int hashCode() {
        final int x_0 = 31;
        int val_1 = 1;
        if ( bar_2 != null ) {
            val_1 += bar_2.hashCode();
        }
        val_1 *= x_0;
        if ( z_3 != null ) {
            val_1 += z_3.hashCode();
        }
        return val_1;
    }

}

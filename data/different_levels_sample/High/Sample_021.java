import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_361 {
    
public int hashCode() {
        final int obj_0 = 31;
        int foo_1 = 1;
        if ( x_2 != null ) {
            foo_1 += x_2.hashCode();
        }
        foo_1 *= obj_0;
        if ( val_3 != null ) {
            foo_1 += val_3.hashCode();
        }
        return foo_1;
    }

}

import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_361 {
    
public int hashCode() {
        int unused_var_107 = 3 * 7;

        final int z_0 = 31;
        int item_1 = 1;
        if ( data_2 != null ) {
            item_1 += data_2.hashCode();
        }
        item_1 *= z_0;
        if ( foo_3 != null ) {
            item_1 += foo_3.hashCode();
        }
        return item_1;
    }

}

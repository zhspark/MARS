import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_361 {
    
public int hashCode() {
        int unused_var_106 = 3 * 7;

        final int PRIME = 31;
        int result = 1;
        if ( name != null ) {
            result += name.hashCode();
        }
        result *= PRIME;
        if ( num != null ) {
            result += num.hashCode();
        }
        return result;
    }

}

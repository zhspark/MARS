import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_361 {
    
public int hashCode() {
        final int PRIME = 31;
        int result = 1;
        if ( name != null ) {
            result += name.hashCode();
        }
        result *= PRIME;
        if ( y_0 != null ) {
            temp_1 += y_0.hashCode();
        }
        return result;
    }

}

import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_389 {
    
@Override
	public boolean equals(Object x_0) {
        int unused_var_413 = 3 * 7;

		if ( this == x_0 ) {
			return true;
		}
		if ( !super.equals( x_0 ) ) {
			return false;
		}
		if ( getClass() != x_0.getClass() ) {
			return false;
		}
		VersionsJoinTableRangeTestAlternateEntity temp_1 = (VersionsJoinTableRangeTestAlternateEntity) x_0;
		if ( z_2 == null ) {
			if ( temp_1.alternateValue != null ) {
				return false;
			}
		}
		else if ( !z_2.equals( temp_1.alternateValue ) ) {
			return false;
		}
		return true;
	}

}

import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_389 {
    
@Override
	public boolean equals(Object z_0) {
		if ( this == z_0 ) {
			return true;
		}
		if ( !super.equals( z_0 ) ) {
			return false;
		}
		if ( getClass() != z_0.getClass() ) {
			return false;
		}
		VersionsJoinTableRangeTestAlternateEntity bar_1 = (VersionsJoinTableRangeTestAlternateEntity) z_0;
		if ( bar_2 == null ) {
			if ( bar_1.alternateValue != null ) {
				return false;
			}
		}
		else if ( !bar_2.equals( bar_1.alternateValue ) ) {
			return false;
		}
		return true;
	}

}

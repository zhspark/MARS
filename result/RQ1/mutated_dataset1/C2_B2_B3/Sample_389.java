import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_389 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
@Override
	public boolean equals(Object val_0) {
		if ( this == val_0 ) {
			return true;
		}
		if ( !super.equals( val_0 ) ) {
			return false;
		}
		if ( getClass() != val_0.getClass() ) {
			return false;
		}
		VersionsJoinTableRangeTestAlternateEntity data_1 = (VersionsJoinTableRangeTestAlternateEntity) val_0;
		if ( temp_2 == null ) {
			if ( data_1.alternateValue != null ) {
				return false;
			}
		}
		else if ( !temp_2.equals( data_1.alternateValue ) ) {
			return false;
		}
		return true;
	}

}

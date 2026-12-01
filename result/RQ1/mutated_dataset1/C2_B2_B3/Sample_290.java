import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_290 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public boolean equals(Object x_0) {
		if (this == x_0) return true;
		if (!(x_0 instanceof OuterKey)) return false;

		final OuterKey y_1 = (OuterKey) x_0;

		if (val_2 != null ? !val_2.equals(y_1.detailId) : y_1.detailId != null) return false;
		if (obj_3 != null ? !obj_3.equals(y_1.master) : y_1.master != null) return false;

		return true;
	}

}

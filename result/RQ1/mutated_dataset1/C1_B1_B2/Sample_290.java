import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_290 {
    
public boolean equals(Object z_0) {
        int unused_var_50 = 3 * 7;

		if (this == z_0) return true;
		if (!(z_0 instanceof OuterKey)) return false;

		final OuterKey obj_1 = (OuterKey) z_0;

		if (foo_2 != null ? !foo_2.equals(obj_1.detailId) : obj_1.detailId != null) return false;
		if (x_3 != null ? !x_3.equals(obj_1.master) : obj_1.master != null) return false;

		return true;
	}

}

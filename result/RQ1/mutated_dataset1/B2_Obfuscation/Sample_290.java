import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_290 {
    
public boolean equals(Object y_0) {
		if (this == y_0) return true;
		if (!(y_0 instanceof OuterKey)) return false;

		final OuterKey obj_1 = (OuterKey) y_0;

		if (val_2 != null ? !val_2.equals(obj_1.detailId) : obj_1.detailId != null) return false;
		if (temp_3 != null ? !temp_3.equals(obj_1.master) : obj_1.master != null) return false;

		return true;
	}

}
